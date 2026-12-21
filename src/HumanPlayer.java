public class HumanPlayer extends Player {
    private Integer userId;
    private Card selectedCard;
    private CardColor chosenColor;

    public HumanPlayer(String name, Integer userId) {
        super(name);
        this.userId = userId;
    }

    public Integer getUserId() { return userId; }
    public void setSelectedCard(Card card) { this.selectedCard = card; }
    public void setChosenColor(CardColor color) { this.chosenColor = color; }

    @Override
    public Card chooseCard(Card top, CardColor activeColor) {
        Card card = selectedCard;
        selectedCard = null;   // dikosongkan agar pilihan lama tidak terbawa ke giliran berikutnya
        return card;
    }

    @Override
    public CardColor chooseColor() {
        CardColor color = chosenColor;
        chosenColor = null;    // dikosongkan agar warna Wild lama tidak terbawa
        return color;
    }
}
