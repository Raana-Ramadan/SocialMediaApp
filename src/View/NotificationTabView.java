package View;

import DAO.NotificationDAO;
import Models.Notification;
import Models.User;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;

public class NotificationTabView {

    private VBox root;
    private int currentUserId;
    private NotificationDAO notificationDAO = new NotificationDAO();

    public NotificationTabView(int userId) {
        this.currentUserId = userId;
        root = new VBox(10);
        root.setPadding(new Insets(10));

        loadNotifications();
    }

    public VBox getView() {
        return root;
    }

    private void loadNotifications() {
        root.getChildren().clear();

        Label title = new Label("Notifications");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 16;");
        root.getChildren().add(title);

        List<Notification> notifications = notificationDAO.getNotificationsForUser(currentUserId);

        if(notifications.isEmpty()){
            root.getChildren().add(new Label("No notifications."));
            return;
        }

        VBox notifBox = new VBox(5);
        for(Notification n : notifications){
            String msg = n.getMessage();

            Label notifLabel = new Label(msg);
            notifLabel.setStyle(n.isRead() ? "-fx-text-fill: gray;" : "-fx-font-weight: bold;");

            // Mark as read on click
            notifLabel.setOnMouseClicked(e -> {
                notificationDAO.markAsRead(n.getId());
                notifLabel.setStyle("-fx-text-fill: gray;");
            });

            notifBox.getChildren().add(notifLabel);
        }

        root.getChildren().add(notifBox);
    }
}