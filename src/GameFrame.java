import java.awt.CardLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
    private MenuPanel menuPanel = new MenuPanel(this);
    private BoardPanel boardPanel = new BoardPanel(this);
    private LeaderboardPanel leaderboardPanel = new LeaderboardPanel(this);

    public GameFrame() {
        setTitle("UNO Game");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });
        setLocationRelativeTo(null);
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(boardPanel, "BOARD");
        mainPanel.add(leaderboardPanel, "LEADERBOARD");
        add(mainPanel);
        showPage("LOGIN");
    }

    public void showPage(String name) {
        if (name.equals("LEADERBOARD")) {
            leaderboardPanel.loadData();
        }
        cardLayout.show(mainPanel, name);
    }

    public void setCurrentUser(Integer userId, String username) {
        this.currentUserId = userId;
        this.currentUsername = username;
    }

    public Integer getCurrentUserId() {
        return currentUserId;
    }

    public void logout() {
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin ingin log out?", "Log Out", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            setCurrentUser(null, null);
            showPage("LOGIN");
        }
    }

    public void confirmExit() {
        boolean jedaSebelumnya = game != null && game.isPaused();
        if (game != null) game.setPaused(true);   // bot berhenti selama dialog terbuka
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Keluar", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
        if (game != null) {
            game.setPaused(jedaSebelumnya);
            refreshView();
        }
    }

    public void startGame(int botCount) {
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer(currentUsername, currentUserId));
        for (int i = 1; i <= botCount; i++) {
            players.add(new BotPlayer("Bot " + i));
        }
        game = new Game(players);
        game.start();
        boardPanel.setGame(game);
        showPage("BOARD");
    }

    public void refreshView() {
        boardPanel.updateBoard();
    }

    public void runBotTurn() {
        if (!game.isGameOver() && !game.isStopped() && game.getCurrentPlayer() instanceof BotPlayer) {
            new BotTurnWorker(game, this).execute();
        }
    }

    public void saveResult() {
        Player pemenang = game.getWinner();
        JOptionPane.showMessageDialog(this, pemenang.getName() + " menang dengan " + game.calculateScore() + " poin!");
        new SaveMatchWorker(game, new MatchDAO()).execute();
        showPage("MENU");
    }
}
