package Main;

import View.LoginView;
import View.MainView;
import View.RegisterView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        showLoginScene();
    }

    public static void showLoginScene() {
        LoginView login = new LoginView();
        primaryStage.setScene(
                new Scene(login.getView(), 400, 300)
        );
        primaryStage.show();
    }

    public static void showMainScene(int userId) {

        MainView mainView = new MainView(userId);

        primaryStage.setScene(
                new Scene(mainView.getView(), 800, 600)
        );
    }
    public static void showRegisterScene() {
        RegisterView register = new RegisterView();
        primaryStage.setScene(new Scene(register.getView(), 400, 350));
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}