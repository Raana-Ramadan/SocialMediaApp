package View;

import DAO.PostDAO;
import DAO.UserDAO;
import Models.Post;
import Models.User;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;

public class SearchView {

    private VBox root;
    private int currentUserId;

    private UserDAO userDAO = new UserDAO();
    private PostDAO postDAO = new PostDAO();

    private VBox searchResultsBox; 
    private VBox detailViewBox;    

    public SearchView(int userId) {
        this.currentUserId = userId;
        root = new VBox(10);
        root.setPadding(new Insets(15));
        buildSearchView();
    }

    public VBox getView() {
        return root;
    }

    private void buildSearchView() {
        root.getChildren().clear();

        Label lblTitle = new Label("Search Users or Posts");
        lblTitle.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        TextField searchField = new TextField();
        searchField.setPromptText("Enter username or post content...");

        Button searchBtn = new Button("Search");

        searchResultsBox = new VBox(5);

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().trim();
            if (query.isEmpty()) return;

            searchResultsBox.getChildren().clear();

           
            List<User> users = userDAO.searchUsersByName(query);
            if (!users.isEmpty()) {
                Label lblUsers = new Label("Users Found:");
                VBox usersBox = new VBox(5);
                for (User u : users) {
                    Button userBtn = new Button(u.getName() + " (ID: " + u.getUserId() + ")");
                    userBtn.setOnAction(ev -> showUserDetails(u.getUserId()));
                    usersBox.getChildren().add(userBtn);
                }
                searchResultsBox.getChildren().addAll(lblUsers, usersBox);
            }

            
            List<Post> posts = postDAO.searchPosts(query);
            if (!posts.isEmpty()) {
                Label lblPosts = new Label("Posts Found:");
                VBox postsBox = new VBox(5);
                for (Post p : posts) {
                    Label postLabel = new Label(p.getContent() + " (by " + p.getUserName() + ")");
                    postsBox.getChildren().add(postLabel);
                }
                searchResultsBox.getChildren().addAll(lblPosts, postsBox);
            }

            if (users.isEmpty() && posts.isEmpty()) {
                searchResultsBox.getChildren().add(new Label("No results found."));
            }
        });

        root.getChildren().addAll(lblTitle, searchField, searchBtn, searchResultsBox);

        
        detailViewBox = new VBox(10);
        detailViewBox.setPadding(new Insets(10));
        root.getChildren().add(detailViewBox);
    }

    private void showUserDetails(int userId) {
        detailViewBox.getChildren().clear();
        searchResultsBox.setVisible(false); 

        User user = userDAO.getUserById(userId);
        if (user == null) return;

        Label lblName = new Label("Name: " + user.getName());
        lblName.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");

        
        Label lblPosts = new Label("Posts:");
        VBox userPostsBox = new VBox(5);
        List<Post> posts = postDAO.getPostsByUser(userId);
        for (Post p : posts) {
            Label postLabel = new Label(p.getContent());
            userPostsBox.getChildren().add(postLabel);
        }

        
        Button backBtn = new Button("Back to Search");
        backBtn.setOnAction(e -> {
            detailViewBox.getChildren().clear();
            searchResultsBox.setVisible(true);
        });

        detailViewBox.getChildren().addAll(lblName, lblPosts, userPostsBox, backBtn);
    }
}