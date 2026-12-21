import java.util.List;

public class Game {
    private List<Player> players;
    private Deck deck;
    private int currentIndex;
    private int direction;
    private CardColor activeColor;
    private Player winner;
    private boolean paused;
    private boolean stopped;

    public Game(List<Player> players) {
        this.players = players;
        this.deck = new Deck();
    }

    public void start() {
        deck.initialize();
        deck.shuffle();
        for (Player p : players) {
            for (int i = 0; i < 7; i++) {
                p.addCard(deck.draw());
            }
        }
        Card pertama = deck.draw();
        while (pertama instanceof WildCard) {   // kartu pertama tidak boleh Wild
            deck.discard(pertama);
            pertama = deck.draw();
        }
        deck.discard(pertama);
        activeColor = pertama.getColor();
        currentIndex = 0;
        direction = 1;
        winner = null;
        paused = false;
        stopped = false;
    }

    public boolean playCard(Player player, Card card) {
        if (card == null || !card.canPlayOn(getTopCard(), activeColor)) {
            return false;
        }
        player.removeCard(card);
        deck.discard(card);
        activeColor = card.getColor();
        // sanksi: sisa satu kartu tetapi belum menekan UNO, ambil 2 kartu
        if (player.getHandSize() == 1 && !player.isSaidUno()) {
            player.addCard(deck.draw());
            player.addCard(deck.draw());
        }
        player.resetUno();
        card.applyEffect(this);
        if (player.getHandSize() == 0) {
            winner = player;
            return true;
        }
        nextTurn();
        return true;
    }

    public Card drawCard(Player player) {
        Card kartu = deck.draw();
        player.addCard(kartu);
        nextTurn();
        return kartu;
    }

    public void nextTurn() {
        currentIndex = (currentIndex + direction + players.size()) % players.size();
    }

    public void skipNext() {
        currentIndex = (currentIndex + direction + players.size()) % players.size();
    }

    public void reverseDirection() {
        direction = -direction;
        if (players.size() == 2) {
            skipNext();
        }
    }

    public void forceDraw(int count) {
        int berikutnya = (currentIndex + direction + players.size()) % players.size();
        for (int i = 0; i < count; i++) {
            players.get(berikutnya).addCard(deck.draw());
        }
        skipNext();
    }

    public void setActiveColor(CardColor color) { this.activeColor = color; }
    public CardColor getActiveColor() { return activeColor; }
    public List<Player> getPlayers() { return players; }
    public Player getCurrentPlayer() { return players.get(currentIndex); }
    public Card getTopCard() { return deck.getTopDiscard(); }
    public boolean isGameOver() { return winner != null; }

    // jeda dan keluar pertandingan
    public void setPaused(boolean paused) { this.paused = paused; }
    public boolean isPaused() { return paused; }
    public void stop() { stopped = true; }
    public boolean isStopped() { return stopped; }
    public Player getWinner() { return winner; }

    public int calculateScore() {
        int total = 0;
        for (Player p : players) {
            if (p != winner) {
                for (Card c : p.getHand()) {
                    total += c.getPoint();
                }
            }
        }
        return total;
    }
}
