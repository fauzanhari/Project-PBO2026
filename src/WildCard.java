public class WildCard extends Card {
    private boolean drawFour;

    public WildCard(boolean drawFour) {
        super(CardColor.WILD);
        this.drawFour = drawFour;
    }

    public boolean isDrawFour() {
        return drawFour;
    }

    @Override
    public boolean canPlayOn(Card top, CardColor activeColor) {
        return true;
    }

    @Override
    public int getPoint() {
        return 50;
    }

    @Override
    public void applyEffect(Game game) {
        CardColor chosen = game.getCurrentPlayer().chooseColor();
        game.setActiveColor(chosen);
        if (drawFour) {
            game.forceDraw(4);
        }
    }
}
