package View;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import DAO.FriendDAO;
import DAO.UserDAO;
import Models.User;

public class FriendView {

    private VBox view;
    private int userId;
    private FriendDAO friendDAO = new FriendDAO();
    private UserDAO userDAO = new UserDAO();

    public FriendView(int userId) {
        this.userId = userId;
        view = new VBox(10);
        view.setPadding(new Insets(10));
        loadFriends();
    }

    public VBox getView() {
        return view;
    }

    private void loadFriends() {
        view.getChildren().clear();

        
        Label friendsLabel = new Label("Friends:");
        VBox friendsBox = new VBox(5);
        List<Integer> friends = friendDAO.getFriends(userId);
        for (Integer fid : friends) {
            String name = userDAO.getUserById(fid).getName();
            Label friendName = new Label(name + " (ID: " + fid + ")");
            friendsBox.getChildren().add(friendName);
        }

       
        Label pendingLabel = new Label("Pending Friend Requests:");
        VBox pendingBox = new VBox(5);
        List<Integer> pending = friendDAO.getPendingRequests(userId);
        for (Integer pid : pending) {
            HBox requestBox = new HBox(5);
            String name = userDAO.getUserById(pid).getName();
            Label pendingName = new Label(name + " (ID: " + pid + ")");
            Button acceptBtn = new Button("Accept");
            acceptBtn.setOnAction(e -> {
                friendDAO.acceptRequest(userId, pid);
                loadFriends();
            });
            requestBox.getChildren().addAll(pendingName, acceptBtn);
            pendingBox.getChildren().add(requestBox);
        }

        
        TextField addField = new TextField();
        addField.setPromptText("Enter user ID or name");

        Button addBtn = new Button("Add Friend");
        addBtn.setOnAction(e -> {
            String input = addField.getText().trim();
            if (input.isEmpty()) return;

            List<User> results = new ArrayList<>();

            
            try {
                int fid = Integer.parseInt(input);
                User u = userDAO.getUserById(fid);
                if (u != null) results.add(u);
            } catch (NumberFormatException ex) {
              
                results.addAll(userDAO.searchUsersByName(input));
            }

           
            Set<Integer> seenIds = new HashSet<>();
            List<User> finalResults = new ArrayList<>();
            for (User u : results) {
                if (u.getUserId() != userId && !seenIds.contains(u.getUserId())) {
                    finalResults.add(u);
                    seenIds.add(u.getUserId());
                }
            }

            if (finalResults.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "No user found.");
                alert.show();
                return;
            }

            
            User selected = finalResults.get(0);
            friendDAO.sendRequest(userId, selected.getUserId());
            Alert alert = new Alert(Alert.AlertType.INFORMATION,
                    "Friend request sent to " + selected.getName());
            alert.show();
            addField.clear();
            loadFriends();
        });

        HBox addFriendBox = new HBox(5, addField, addBtn);

        view.getChildren().addAll(friendsLabel, friendsBox, pendingLabel, pendingBox, addFriendBox);
    }
}