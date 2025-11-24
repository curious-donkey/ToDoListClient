package nathanielnarofsky.todolist.todolistclient;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {
    @FXML
    private Button enterButton;
    
    @FXML
    private Button backToLoginButton;

    @FXML
    private Label registerLabel;

    @FXML
    private Label userNameLabel;
    @FXML
    private TextField usernameField;

    @FXML
    private Label emailLabel;

    @FXML
    private TextField emailField;
    
    @FXML
    private Label passwordLabel;

    @FXML
    private TextField passwordField;

    @FXML
    private Label confirmPasswordLabel;

    @FXML
    private TextField confirmPasswordField;

    


    private String username;
    private String email;
    private String password;
    private String confirmPassword;
    @FXML
    protected void onHelloButtonClick() {
        if (this.password.equals(this.confirmPassword)) {
            //continue to activate the serverside code
            if (this.username != null && this.email != null && this.password != null) {
                //send to server
                //activate message to server method
                APIAccessor client = new APIAccessor(username, email, password);
                String response = client.sendRegisterMessage();
                registerLabel.setText(response);

            } else {
                //error message
                if (this.username == null) {
                    userNameLabel.setText("Username cannot be empty");
                }
                if (this.email == null) {
                    emailLabel.setText("Email cannot be empty");
                }
                if (this.password == null) {
                    passwordLabel.setText("Password cannot be empty");
                }
            }
        } else {
            confirmPasswordLabel.setText("Passwords do not match");
            passwordLabel.setText("Passwords do not match");
        } 
            
    }


    @FXML
    protected void enterUserName() {
        this.username = usernameField.getText();
        this.userNameLabel.setText(this.username);

    }

    @FXML
    protected void enterEmail() {
        this.email = emailField.getText();
        this.emailLabel.setText(this.email);
    }

    @FXML
    protected void enterPassword() {
        this.password = passwordField.getText();
        this.passwordLabel.setText(this.password);
    }

    @FXML
    protected void enterConfirmPassword() {
        this.confirmPassword = confirmPasswordField.getText();
        this.confirmPasswordLabel.setText(this.confirmPassword);

    }

    @FXML
    protected void goToMainMenu() throws IOException {
        // Logic to navigate to the main menu
        goToLoginView();
    }

    @FXML
    protected void goToLoginView() throws IOException {
        // Logic to switch to the login view
     Stage stage = (Stage) backToLoginButton.getScene().getWindow();
        // Load new FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
        Scene newScene = new Scene(loader.load());


        stage.setScene(newScene);
        stage.show();
    }



}