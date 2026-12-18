import java.util.ArrayList;
import java.util.List;

public abstract class Player {

    protected String name;
    protected List<Card> hand = new ArrayList<>();
    protected boolean saidUno;

    public Player(String name) {
        this.name = name;
    }

    // ===================== DATA PEMAIN =====================
    public String getName() {
        return name;
    }

    public List<Card> getHand() {
        return hand;
    }

    public int getHandSize() {
        return hand.size();
    }

    // ===================== KARTU DI TANGAN =====================
    public void addCard(Card card) {
        hand.add(card);
    }

    public void removeCard(Card card) {
        hand.remove(card);
    }

    public boolean hasWon() {
        return hand.isEmpty();
    }

    public int getHandPoints() {
        int total = 0;
        for (Card card : hand) {
            total += card.getPoints();   
        }
        return total;
    }

    // ===================== UNO =====================

    public void sayUno() {
        saidUno = true;
    }

    public boolean isSaidUno() {
        return saidUno;
    }

    public void resetUno() {
        saidUno = false;
    }

    // ===================== METHOD ABSTRACT =====================

    public abstract Card chooseCard(Card top, CardColor activeColor);

    public abstract CardColor chooseColor();
}