package View;

import Main.MainApp;
import DAO.UserDAO;
import Models.User;
import Utils.PasswordUtil;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class RegisterView {

    private VBox root;

    public RegisterView() {

        root = new VBox(15);
        root.setAlignment(Pos.CENTER);

        Label title = new Label("Register");

        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button registerButton = new Button("Create Account");
        Button backButton = new Button("Back to Login");

        registerButton.setOnAction(e -> {

            String hashedPassword = PasswordUtil.hashPassword(passwordField.getText());

            User user = new User(
                    nameField.getText(),
                    emailField.getText(),
                    hashedPassword
            );

            UserDAO dao = new UserDAO();
            boolean success = dao.registerUser(user);

            if (success) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Account Created Successfully!");
                alert.show();

                MainApp.showLoginScene();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Registration Failed");
                alert.show();
            }
        });

        backButton.setOnAction(e -> {
            MainApp.showLoginScene();
        });

        root.getChildren().addAll(
                title,
                nameField,
                emailField,
                passwordField,
                registerButton,
                backButton
        );
    }

    public VBox getView() {
        return root;
    }
}