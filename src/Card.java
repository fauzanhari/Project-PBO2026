public abstract class Card implements Playable, Scorable {
    protected CardColor color;

    public Card(CardColor color) {
        this.color = color;
    }

    public CardColor getColor() {
        return color;
    }

    public abstract boolean canPlayOn(Card top, CardColor activeColor);
    public abstract int getPoint();
    public abstract void applyEffect(Game game);
}
