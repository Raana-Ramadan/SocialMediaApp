package View;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;


public class MainView {

    private BorderPane root;
    private int userId;

    public MainView(int userId) {
        this.userId = userId;
        root = new BorderPane();
        createTabs();
    }

    private void createTabs() {

        TabPane tabPane = new TabPane();

        Tab newsFeedTab =
                new Tab("News Feed",
                        new NewsFeedView(userId).getView());

        Tab friendsTab =
                new Tab("Friends",
                        new FriendView(userId).getView());

        Tab profileTab =
                new Tab("Profile",
                        new ProfileView(userId).getView());

        Tab searchTab = new Tab("Search",
                new SearchView(userId).getView());

        Tab notificationsTab =
                new Tab("Notifications",
                        new NotificationTabView(userId).getView());

        Tab logoutTab =
                new Tab("Logout",
                        new LogoutView().getView());

        tabPane.getTabs().addAll(
                newsFeedTab,
                friendsTab,
                profileTab,
                searchTab,        
                notificationsTab,
                logoutTab
        );

        root.setCenter(tabPane);
    }

    public BorderPane getView() {
        return root;
    }
}