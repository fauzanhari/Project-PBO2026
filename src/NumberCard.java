public class NumberCard extends Card {
    private int number;

    public NumberCard(CardColor color, int number) {
        super(color);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean canPlayOn(Card top, CardColor activeColor) {
        if (color == activeColor) return true;
        if (top instanceof NumberCard) {
            return ((NumberCard) top).getNumber() == number;
        }
        return false;
    }

    @Override
    public int getPoint() {
        return number;
    }

    @Override
    public void applyEffect(Game game) {
        // kartu angka tidak punya efek
    }
}
