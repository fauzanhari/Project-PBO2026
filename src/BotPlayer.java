public class BotPlayer extends Player {

    public BotPlayer(String name) {
        super(name);
    }

    @Override
    public Card chooseCard(Card top, CardColor activeColor) {
        for (Card c : hand) {
            if (c.canPlayOn(top, activeColor)) {
                if (hand.size() == 2) {
                    sayUno();
                }
                return c;
            }
        }
        return null;
    }

    @Override
    public CardColor chooseColor() {
        int merah = 0, kuning = 0, hijau = 0, biru = 0;
        for (Card c : hand) {
            if (c.getColor() == CardColor.MERAH) merah++;
            else if (c.getColor() == CardColor.KUNING) kuning++;
            else if (c.getColor() == CardColor.HIJAU) hijau++;
            else if (c.getColor() == CardColor.BIRU) biru++;
        }
        if (merah >= kuning && merah >= hijau && merah >= biru) return CardColor.MERAH;
        if (kuning >= hijau && kuning >= biru) return CardColor.KUNING;
        if (hijau >= biru) return CardColor.HIJAU;
        return CardColor.BIRU;
    }
}