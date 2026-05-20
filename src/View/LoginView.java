package View;

import Main.MainApp;
import DAO.UserDAO;
import Models.User;
import Utils.PasswordUtil;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class LoginView {

    private VBox root;

    public LoginView() {

        root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        Label title = new Label("Login");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");

        loginButton.setOnAction(e -> {

            UserDAO dao = new UserDAO();
            User user = dao.getUserByEmail(emailField.getText());

            if (user != null &&
            	    PasswordUtil.checkPassword(passwordField.getText(), user.getPasswordHash()))  {
            	
                MainApp.showMainScene(user.getUserId()); 
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Invalid Email or Password");
                alert.show();
            }
        });

        registerButton.setOnAction(e -> {
            MainApp.showRegisterScene(); 
        });

        root.getChildren().addAll(
                title,
                emailField,
                passwordField,
                loginButton,
                registerButton
        );
    }

    public VBox getView() {
        return root;
    }
}