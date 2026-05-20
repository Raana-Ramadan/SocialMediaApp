package Models;

public class Profile {

    private int profileId;
    private int userId;
    private String bio;
    private String profilePicturePath;

    public Profile(int profileId, int userId, String bio, String profilePicturePath) {
        this.profileId = profileId;
        this.userId = userId;
        this.bio = bio;
        this.profilePicturePath = profilePicturePath;
    }

    public Profile(int userId, String bio, String profilePicturePath) {
        this(0, userId, bio, profilePicturePath);
    }


    public int getProfileId() {
        return profileId;
    }

    public int getUserId() {
        return userId;
    }

    public String getBio() {
        return bio;
    }

    public String getProfilePicturePath() {
        return profilePicturePath;
    }


    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setProfilePicturePath(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
    }
}