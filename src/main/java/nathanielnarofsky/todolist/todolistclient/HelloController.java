package nathanielnarofsky.todolist.todolistclient;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HelloController {
   
    private String userName;
    private String password;


    @FXML
    private Button helloButton;
    @FXML
    private Button offlineButton;

    @FXML
    private Button registerButton;

    @FXML
    private TextField userNameTextField;
    @FXML
    private TextField passwordTextField;

    @FXML
    private Button exitButton;

    @FXML
    private Button forgotPasswordButton;


    @FXML
protected void onHelloButtonClick() throws IOException {
    if (userName == null || password == null) {
        onUserNameEntered();
        onPasswordEntered();    
    }
    if (userName == null || password == null) {
        // Handle missing username or password
        userNameTextField.setPromptText("Please enter username");
        passwordTextField.setPromptText("Please enter password");
        return;
    }
    if (userName != null && password != null) {
        // Proceed with login logic

        APIAccessor dbGetter = new APIAccessor(userName, password);
        String loginResult = dbGetter.checkCredentials();

        if (loginResult.equals("success")){
            //
            switchToListView(userName, password);
        }
        else {
            // Handle login failure
            userNameTextField.clear();
            passwordTextField.clear();
            userNameTextField.setPromptText("Login failed, try again");
            passwordTextField.setPromptText("Login failed, try again");
        }
        

    }
}

   

    private void switchToListView(String userName, String password) throws IOException {
        // Logic to switch to the main view
        //this is for switching to a new permission level in the rest api
        //it is contingent on having a session code from the server

        APIAccessor client = new APIAccessor(userName, password);
        String sessionCode = client.getSessionCodeFromRestAPI(userName, password);
        Stage stage = (Stage) helloButton.getScene().getWindow();
        // Load new FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));
        Scene newScene = new Scene(loader.load());
    

        MainViewController controller = loader.getController(); // This is the specific controller instance
        controller.setAPIAccessor(client);
        controller.setSessionCode(sessionCode);
        // Alter the controller switch before switching scenes
        controller.setActiveUser(userName);
        controller.setActiveUserName(userName);
        controller.setActiveUserPassword(password);
        // Now switch to the new scene

        stage.setScene(newScene);
        stage.show();

    }
    
    @FXML
    protected void onRegisterButtonClick() throws IOException {
        //
        Stage stage = (Stage) registerButton.getScene().getWindow();
        // Load new FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("register-view.fxml"));
        Scene newScene = new Scene(loader.load());

        // Switch to the new scene
        stage.setScene(newScene);
        stage.show();

    }




    @FXML
    protected void onExitButtonClick() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    protected void onUserNameEntered() {
        this.userName = userNameTextField.getText();
    }

    @FXML
    protected void onPasswordEntered() {
        this.password = passwordTextField.getText();
    }

    @FXML
    protected void onForgotPasswordButtonClick() throws IOException {
        //
        Stage stage = (Stage) forgotPasswordButton.getScene().getWindow();
        // Load new FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("forgotPassword-view.fxml"));
        Scene newScene = new Scene(loader.load());

        // Switch to the new scene
        stage.setScene(newScene);
        stage.show();

    }
}

