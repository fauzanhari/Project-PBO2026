import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class GameFrame extends JFrame {
    private Game game;
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private Integer currentUserId;
    private String currentUsername;

    private LoginPanel loginPanel = new LoginPanel(this);
    // private MenuPanel menuPanel = new MenuPanel(this);
    // private BoardPanel boardPanel = new BoardPanel(this);
    // private LeaderboardPanel leaderboardPanel = new LeaderboardPanel(this);

    public GameFrame() {
        setTitle("UNO Game");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mainPanel.add(loginPanel, "LOGIN");
        // mainPanel.add(menuPanel, "MENU");
        // mainPanel.add(boardPanel, "BOARD");
        // mainPanel.add(leaderboardPanel, "LEADERBOARD");
        add(mainPanel);
        showPage("LOGIN");
    }

    public void showPage(String name) {

    }

    public void setCurrentUser(Integer userId, String username) {
        this.currentUserId = userId;
        this.currentUsername = username;
    }

    public Integer getCurrentUserId() {
        return currentUserId;
    }

    public void startGame(int botCount) {

    }

    public void refreshView() {

    }

    public void runBotTurn() {

    }

    public void saveResult() {

    }
}
