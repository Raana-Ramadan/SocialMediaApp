package View;

import Main.MainApp;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class LogoutView {

    private VBox root;

    public LogoutView() {
        root = new VBox(10);
        root.setPadding(new Insets(15));

        Button btnLogout = new Button("Logout");
        btnLogout.setOnAction(e -> MainApp.showLoginScene());

        root.getChildren().add(btnLogout);
    }

    public VBox getView() {
        return root;
    }
}