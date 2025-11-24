package nathanielnarofsky.todolist.todolistclient;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ForgotPasswordController {
   
    @FXML
    private Label userNameLabel;

    @FXML
    private Label codeLabel;

    @FXML
    private Label newPasswordLabel;

    @FXML
    private Label confirmPasswordLabel;

    @FXML
    private Label errorLabel;


    @FXML
    private TextField userNameTextField;

    @FXML
    private TextField codeTextField;

    @FXML
    private TextField newPasswordTextField;

    @FXML
    private TextField confirmPasswordTextField;

    @FXML
    private Button confirmButton;

    @FXML
    private Button cancelButton;

    private String userName;
    private String code;
    private String newPassword;
    private String confirmPassword;
    private String email; // You might want to add an email field as well


    @FXML
    protected void onCompleteButtonClick() {
        if (!newPassword.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match");
            return;
        }
        if (userName == null || code == null || newPassword == null || confirmPassword == null) {
            errorLabel.setText("Please fill out all fields");
            return;
        }
        else {
            APIAccessor apiAccessor = new APIAccessor(userName, email, newPassword, code);
            apiAccessor.changeForgottenPassword();
            errorLabel.setText(apiAccessor.changeForgottenPassword());
        }





    }
    @FXML
    protected void onCancelButtonClick() throws IOException {
         Stage stage = (Stage) cancelButton.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
        Scene newScene = new Scene(loader.load());
        stage.setScene(newScene);
        stage.show();
    }
    @FXML
    protected void onEnterUserName() {
        userName = userNameTextField.getText();
        userNameLabel.setText(userName);
    }

    @FXML
    protected void onEnterCode() {
        code = codeTextField.getText();
        codeLabel.setText(code);
    }

    @FXML
    protected void onEnterNewPassword() {
        newPassword = newPasswordTextField.getText();
        newPasswordLabel.setText(newPassword);
    }

    @FXML
    protected void onEnterConfirmPassword() {
        confirmPassword = confirmPasswordTextField.getText();
        confirmPasswordLabel.setText(confirmPassword);
    }


}