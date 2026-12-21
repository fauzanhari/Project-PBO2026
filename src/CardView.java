import java.awt.*;
import javax.swing.ImageIcon;
import javax.swing.JComponent;

public class CardView extends JComponent {
    private Card card;            // null berarti kartu tertutup (bagian belakang)
    private Image image;
    private int angle;            // TODO: dipakai bila kartu ingin ditampilkan miring
    private Color tint;
    private boolean highlighted;

    public CardView(Card card) {
        this.card = card;
        String path = namaFile();
        if (!new java.io.File(path).exists()) {
            System.err.println("File kartu tidak ditemukan: " + new java.io.File(path).getAbsolutePath());
        }
        this.image = new ImageIcon(path).getImage();
        setPreferredSize(new Dimension(82, 128));
    }

    public Card getCard() { return card; }
    public void setTint(Color c) { this.tint = c; repaint(); }
    public void setHighlighted(boolean h) { this.highlighted = h; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        if (tint != null) {
            g.setColor(tint);   // contoh: new Color(0, 0, 0, 90) untuk meredupkan kartu
            g.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        }
        if (highlighted) {
            g.setColor(Color.ORANGE);
            for (int i = 0; i < 4; i++) {
                g.drawRoundRect(i, i, getWidth() - 1 - 2 * i, getHeight() - 1 - 2 * i, 12, 12);
            }
        }
    }

    private String namaFile() {
        String folder = "assets/cards/individual/";
        if (card == null) {
            return folder + "card back/card_back.png";
        }
        if (card instanceof WildCard) {
            return ((WildCard) card).isDrawFour() ? folder + "wild/4_plus.png" : folder + "wild/wild_card.png";
        }
        String warna = namaWarna();
        if (card instanceof NumberCard) {
            return folder + warna + "/" + ((NumberCard) card).getNumber() + "_" + warna + ".png";
        }
        ActionType jenis = ((ActionCard) card).getType();
        String awalan = "2plus";
        if (jenis == ActionType.SKIP) awalan = "block";
        if (jenis == ActionType.REVERSE) awalan = "inverse";
        return folder + warna + "/" + awalan + "_" + warna + ".png";
    }

    private String namaWarna() {
        if (card.getColor() == CardColor.MERAH) return "red";
        if (card.getColor() == CardColor.KUNING) return "yellow";
        if (card.getColor() == CardColor.HIJAU) return "green";
        return "blue";
    }
}