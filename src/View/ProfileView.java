package View;

import DAO.PostDAO;
import DAO.ProfileDAO;
import Models.Post;
import Models.Profile;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

import java.sql.Timestamp;
import java.util.List;

public class ProfileView {

    private VBox root;
    private int userId;
    private Profile profile;

    private PostDAO postDAO = new PostDAO();

    public ProfileView(int userId) {
        this.userId = userId;
        root = new VBox(10);
        root.setPadding(new Insets(15));

        buildView();
    }

    private void buildView() {
        root.getChildren().clear();

        Label lblTitle = new Label("Your Profile");
        lblTitle.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        
        profile = new ProfileDAO().getProfileByUserId(userId);

        
        Label lblName = new Label("Name: " + getUserName());
        lblName.setStyle("-fx-font-weight: bold;");

   
        Label lblBioTitle = new Label("Bio:");
        Label lblBioText = new Label(); 
        lblBioText.setWrapText(true);   
        Button btnEditBio = new Button("Edit Bio");

        
        if(profile != null && profile.getBio() != null && !profile.getBio().isEmpty()){
            lblBioText.setText(profile.getBio());
        } else {
            lblBioText.setText("No bio yet.");
        }

       
        btnEditBio.setOnAction(e -> {
            TextArea txtBio = new TextArea(lblBioText.getText());
            txtBio.setPrefRowCount(3);

            Button btnSaveBio = new Button("Save Bio");
            btnSaveBio.setOnAction(ev -> {
                String newBio = txtBio.getText();
                ProfileDAO dao = new ProfileDAO();

                if(profile != null){
                    profile.setBio(newBio);
                    dao.updateProfile(profile);
                } else {
                    profile = new Profile(userId, newBio, null);
                    dao.createProfile(profile);
                }

                
                lblBioText.setText(newBio.isEmpty() ? "No bio yet." : newBio);

                int index = root.getChildren().indexOf(txtBio);
                root.getChildren().set(index, lblBioText);
                root.getChildren().set(index + 1, btnEditBio);
            });

            
            int index = root.getChildren().indexOf(lblBioText);
            root.getChildren().set(index, txtBio);
            root.getChildren().set(index + 1, btnSaveBio);
        });

    
        Label lblNewPost = new Label("Create New Post:");
        TextArea txtPost = new TextArea();
        txtPost.setPromptText("What's on your mind?");
        txtPost.setPrefRowCount(3);

        
        Label lblPrivacy = new Label("Privacy:");
        ComboBox<String> privacyBox = new ComboBox<>();
        privacyBox.getItems().addAll("PUBLIC", "FRIENDS", "PRIVATE");
        privacyBox.setValue("PUBLIC"); // default

        Button btnPost = new Button("Post");
        btnPost.setOnAction(e -> {
            String content = txtPost.getText();
            String privacy = privacyBox.getValue(); 

            if(content != null && !content.trim().isEmpty()){
                Post newPost = new Post();
                newPost.setUserId(userId);
                newPost.setContent(content);
                newPost.setPrivacy(privacy); 
                newPost.setCreatedAt(new Timestamp(System.currentTimeMillis()));
                postDAO.createPost(newPost);
                txtPost.clear();
                loadUserPosts(); 
            }
        });

        
        HBox postControls = new HBox(10, txtPost, privacyBox, btnPost);
        
        
        Label lblPosts = new Label("Your Posts:");
        VBox userPostsBox = new VBox(10);
        
        root.getChildren().addAll(
        	    lblTitle, lblName, lblBioTitle, lblBioText, btnEditBio,
        	    lblNewPost, postControls,   
        	    lblPosts, userPostsBox
        	);

        loadUserPosts(); 

    }

    private void loadUserPosts() {
        
        VBox userPostsBox = (VBox) root.getChildren().get(root.getChildren().size() - 1);
        userPostsBox.getChildren().clear();

        List<Post> posts = postDAO.getPostsByUser(userId);
        for(Post post : posts){
            VBox postNode = createPostNode(post);
            userPostsBox.getChildren().add(postNode);
        }
    }

    private VBox createPostNode(Post post){
        VBox postBox = new VBox(5);
        postBox.setStyle("-fx-border-color: gray; -fx-padding: 10; -fx-background-color: #f5f5f5;");

        Label content = new Label(post.getContent());
        Label time = new Label(post.getCreatedAt().toString());
        time.setStyle("-fx-font-size: 10; -fx-text-fill: gray;");

        postBox.getChildren().addAll(content, time);
        return postBox;
    }

    private String getUserName(){
        
        return new DAO.UserDAO().getUserById(userId).getName();
    }

    public VBox getView() {
        return root;
    }
}