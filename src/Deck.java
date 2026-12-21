import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> drawPile = new ArrayList<>();
    private List<Card> discardPile = new ArrayList<>();

    public void initialize() {
        drawPile.clear();
        discardPile.clear();
        CardColor[] warna = {CardColor.MERAH, CardColor.KUNING, CardColor.HIJAU, CardColor.BIRU};
        for (CardColor c : warna) {
            drawPile.add(new NumberCard(c, 0));
            for (int n = 1; n <= 9; n++) {
                drawPile.add(new NumberCard(c, n));
                drawPile.add(new NumberCard(c, n));
            }
            for (int i = 0; i < 2; i++) {
                drawPile.add(new ActionCard(c, ActionType.SKIP));
                drawPile.add(new ActionCard(c, ActionType.REVERSE));
                drawPile.add(new ActionCard(c, ActionType.DRAW_TWO));
            }
        }
        for (int i = 0; i < 4; i++) {
            drawPile.add(new WildCard(false));
            drawPile.add(new WildCard(true));
        }
    }

    public void shuffle() {
        Collections.shuffle(drawPile);
    }

    public Card draw() {
        if (drawPile.isEmpty()) {
            refillFromDiscard();
        }
        if (drawPile.isEmpty()) {
            return null;   // semua kartu sedang dipegang pemain, tidak ada yang bisa diambil
        }
        return drawPile.remove(drawPile.size() - 1);
    }

    public void discard(Card card) {
        discardPile.add(card);
    }

    public Card getTopDiscard() {
        return discardPile.get(discardPile.size() - 1);
    }

    private void refillFromDiscard() {
        Card top = discardPile.remove(discardPile.size() - 1);
        drawPile.addAll(discardPile);
        discardPile.clear();
        discardPile.add(top);
        shuffle();
    }
}
