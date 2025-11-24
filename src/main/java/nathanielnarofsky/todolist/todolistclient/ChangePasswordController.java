package nathanielnarofsky.todolist.todolistclient;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ChangePasswordController {
    @FXML
    private Label userNameLabel;
    private String userName;
    private String oldPassword;
    private String changedPassword;
    private String confirmPassword;

    @FXML
    private Label oldPasswordLabel;

    @FXML
    private Label newPasswordLabel;

    @FXML
    private Label confirmPasswordLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private TextField userNameTextField;

    @FXML
    private TextField oldPasswordTextField;

    @FXML
    private TextField newPasswordTextField;

    @FXML
    private TextField confirmPasswordTextField;

    @FXML
    private Button confirmButton;

    @FXML
    private Button cancelButton;

    @FXML
    private Button forgotPasswordButton;

    @FXML
    protected void onUserNameEntered() {
        this.userName = userNameTextField.getText();
        userNameLabel.setText("User: " + this.userName);
    }

    @FXML
    protected void onOldPasswordEntered() {
        this.oldPassword = oldPasswordTextField.getText();
        oldPasswordLabel.setText("Old Password: " + this.oldPassword);
    }
    @FXML
    protected void onNewPasswordEntered() {
        this.changedPassword = newPasswordTextField.getText();
        newPasswordLabel.setText("New Password: " + this.changedPassword);
    }
    @FXML
    protected void onConfirmPasswordEntered() {
        this.confirmPassword = confirmPasswordTextField.getText();
        confirmPasswordLabel.setText("Confirm Password: " + this.confirmPassword);
    }
    @FXML
    @SuppressWarnings("UnnecessaryReturnStatement")
    protected void onConfirmButtonClick() {
        //
        if (!changedPassword.equals(confirmPassword)) {
            confirmPasswordLabel.setText("Passwords do not match");
            confirmPasswordTextField.clear();
            return;
        }
        if (changedPassword.equals(oldPassword)) {
            confirmPasswordLabel.setText("New password cannot be the same as old password");
            confirmPasswordTextField.clear();
            return;
        }
        if (userName.equals("") || oldPassword.equals("") || changedPassword.equals("") || confirmPassword.equals("")) {
            confirmPasswordLabel.setText("Please fill out all fields");
            return;
        }
        else {
            APIAccessor apiAccessor = new APIAccessor(userName, oldPassword, changedPassword);
            apiAccessor.checkCredentials();
            if (apiAccessor.checkCredentials().equals("success")) {
                apiAccessor.changePasswordNow();
                statusLabel.setText("Password changed successfully");

            }
            else {
                statusLabel.setText("Incorrect username or password");
            }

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
    protected void onForgotPasswordButtonClick() throws IOException {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("forgotPassword-view.fxml"));
        Scene newScene = new Scene(loader.load());
        stage.setScene(newScene);
        stage.show();
        APIAccessor apiAccessor = new APIAccessor(userName);
        apiAccessor.sendResetEmail();
    }




}