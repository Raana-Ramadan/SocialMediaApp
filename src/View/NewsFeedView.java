package View;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.util.List;

import DAO.CommentDAO;
import DAO.LikeDAO;
import DAO.PostDAO;
import DAO.NotificationDAO;

import Models.Comment;
import Models.Notification;
import Models.Post;

public class NewsFeedView {

    private VBox view;
    private int userId;

    private PostDAO postDAO = new PostDAO();
    private LikeDAO likeDAO = new LikeDAO();
    private CommentDAO commentDAO = new CommentDAO();
    private NotificationDAO notificationDAO = new NotificationDAO(); // ✅ NEW

    public NewsFeedView(int userId) {
        this.userId = userId;
        view = new VBox(10);
        view.setPadding(new Insets(10));
        loadNewsFeed();
    }

    public VBox getView() {
        return view;
    }

    private void loadNewsFeed() {
        view.getChildren().clear();
        List<Post> feed = postDAO.getNewsFeed(userId);

        for (Post post : feed) {
            VBox postBox = createPostNode(post);
            view.getChildren().add(postBox);
        }
    }

    private VBox createPostNode(Post post) {

        VBox postBox = new VBox(5);
        postBox.setStyle("-fx-border-color: gray; -fx-padding: 10; -fx-background-color: #f5f5f5;");

        Label userLabel = new Label(post.getUserName());  
        userLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        Label contentLabel = new Label(post.getContent());
        Label timeLabel = new Label(post.getCreatedAt().toString());
        timeLabel.setStyle("-fx-font-size: 10; -fx-text-fill: gray;");
        postBox.getChildren().addAll(userLabel, timeLabel, contentLabel);


       
        if (post.getImagePath() != null && !post.getImagePath().isEmpty()) {
            ImageView imageView = new ImageView(new Image("file:" + post.getImagePath()));
            imageView.setFitWidth(200);
            imageView.setPreserveRatio(true);
            postBox.getChildren().add(imageView);
        }

    
        int likeCount = likeDAO.countLikes(post.getId());
        Button likeBtn = new Button("Like (" + likeCount + ")");

        likeBtn.setOnAction(e -> {
            if (!likeDAO.isLiked(userId, post.getId())) {
                boolean success = likeDAO.addLike(userId, post.getId());

                if (success) {
                    if (post.getUserId() != userId) {
                       
                        String likerName = new DAO.UserDAO().getUserById(userId).getName();

                        Notification notification = new Notification(
                                userId,
                                post.getUserId(),
                                "LIKE",
                                post.getId(),
                                likerName + " liked your post"
                        );

                        NotificationDAO.addNotification(notification);
                    }
                    loadNewsFeed();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Already liked!");
                alert.show();
            }
        });

       
        VBox commentBox = new VBox(2);
        List<Comment> comments = commentDAO.getCommentsByPost(post.getId());

        for (Comment comment : comments) {
            
            String commenterName = new DAO.UserDAO().getUserById(comment.getUserId()).getName();
            Label commentLabel = new Label(commenterName + ": " + comment.getContent());
            commentBox.getChildren().add(commentLabel);
        }

        TextField commentField = new TextField();
        commentField.setPromptText("Write a comment...");
        Button commentBtn = new Button("Comment");

        commentBtn.setOnAction(e -> {
            String text = commentField.getText();
            if (!text.isEmpty()) {
                boolean success = commentDAO.addComment(userId, post.getId(), text);

                if (success && post.getUserId() != userId) {
                    String commenterName = new DAO.UserDAO().getUserById(userId).getName();

                    Notification notification = new Notification(
                            userId,
                            post.getUserId(),
                            "COMMENT",
                            post.getId(),
                            commenterName + " commented on your post"
                    );

                    NotificationDAO.addNotification(notification);
                }

                commentField.clear();
                loadNewsFeed();
            }
        });
      

        HBox commentInput = new HBox(5, commentField, commentBtn);

        postBox.getChildren().addAll(likeBtn, commentBox, commentInput);

        return postBox;
    }
}