public class ActionCard extends Card {
    private ActionType type;

    public ActionCard(CardColor color, ActionType type) {
        super(color);
        this.type = type;
    }

    public ActionType getType() {
        return type;
    }

    @Override
    public boolean canPlayOn(Card top, CardColor activeColor) {
        if (color == activeColor) return true;
        if (top instanceof ActionCard) {
            return ((ActionCard) top).getType() == type;
        }
        return false;
    }

    @Override
    public int getPoint() {
        return 20;
    }

    @Override
    public void applyEffect(Game game) {
        if (type == ActionType.SKIP) {
            game.skipNext();
        } else if (type == ActionType.REVERSE) {
            game.reverseDirection();
        } else if (type == ActionType.DRAW_TWO) {
            game.forceDraw(2);
        }
    }
}
