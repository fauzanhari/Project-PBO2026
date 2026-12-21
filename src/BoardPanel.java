import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class BoardPanel extends JPanel implements ActionListener {
    private GameFrame frame;
    private Game game;
    private JLabel labelGiliran = new JLabel();
    private JButton tombolUno = new JButton("UNO!");
    private JButton tombolPause = new JButton("Pause");
    private JButton tombolKeluar = new JButton("Keluar Pertandingan");
    private List<CardView> kartuTangan = new ArrayList<>();

    public BoardPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        labelGiliran.setFont(Theme.TOMBOL);
        labelGiliran.setForeground(Color.WHITE);
        tombolUno.setFont(Theme.JUDUL);
        tombolUno.setBackground(Theme.KUNING);
        tombolUno.addActionListener(this);
        tombolPause.setFont(Theme.TOMBOL);
        tombolKeluar.setFont(Theme.TOMBOL);
        tombolPause.addActionListener(this);
        tombolKeluar.addActionListener(this);
    }

    public void setGame(Game game) {
        this.game = game;
        updateBoard();
    }

    public void updateBoard() {
        removeAll();
        kartuTangan.clear();
        Player sekarang = game.getCurrentPlayer();
        Player pemain = game.getPlayers().get(0);

        // bagian atas: giliran dan jumlah kartu bot di kiri, tombol Pause dan Keluar di kanan
        JPanel atas = panelBening(new FlowLayout(FlowLayout.LEFT, 24, 0));
        labelGiliran.setText((game.isPaused() ? "[DIJEDA]  " : "") + "Giliran: " + sekarang.getName() + "    Warna aktif: " + game.getActiveColor());
        atas.add(labelGiliran);
        for (Player p : game.getPlayers()) {
            if (p instanceof BotPlayer) {
                JLabel info = new JLabel(p.getName() + ": " + p.getHandSize() + " kartu" + (p == sekarang ? " (jalan)" : ""));
                info.setFont(Theme.NORMAL);
                info.setForeground(Color.WHITE);
                atas.add(info);
            }
        }
        JPanel tombolAtas = panelBening(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolPause.setText(game.isPaused() ? "Lanjutkan" : "Pause");
        tombolAtas.add(tombolPause);
        tombolAtas.add(tombolKeluar);
        JPanel barisAtas = panelBening(new BorderLayout());
        barisAtas.add(atas, BorderLayout.WEST);
        barisAtas.add(tombolAtas, BorderLayout.EAST);
        add(barisAtas, BorderLayout.NORTH);

        // bagian tengah: kartu teratas dan tumpukan dek
        JPanel tengah = panelBening(new FlowLayout(FlowLayout.CENTER, 40, 60));
        tengah.add(new CardView(game.getTopCard()));
        CardView dek = new CardView(null);   // tumpukan kartu tertutup
        dek.setToolTipText("Klik untuk mengambil kartu");
        dek.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onDeckClicked();
            }
        });
        tengah.add(dek);
        add(tengah, BorderLayout.CENTER);

        // bagian bawah: kartu di tangan pemain dan tombol UNO
        JPanel tangan = panelBening(new FlowLayout(FlowLayout.CENTER, 6, 6));
        for (Card c : pemain.getHand()) {
            CardView v = new CardView(c);
            v.setHighlighted(sekarang == pemain && c.canPlayOn(game.getTopCard(), game.getActiveColor()));
            v.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    onCardClicked(v.getCard());
                }
            });
            kartuTangan.add(v);
            tangan.add(v);
        }
        JScrollPane gulir = new JScrollPane(tangan, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        gulir.setOpaque(false);
        gulir.getViewport().setOpaque(false);
        gulir.setBorder(null);
        gulir.setPreferredSize(new Dimension(800, 160));

        JPanel bawah = panelBening(new BorderLayout(10, 0));
        bawah.add(gulir, BorderLayout.CENTER);
        bawah.add(tombolUno, BorderLayout.EAST);
        add(bawah, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    public void onCardClicked(Card card) {
        if (game.isGameOver() || game.isPaused() || !(game.getCurrentPlayer() instanceof HumanPlayer)) return;
        HumanPlayer pemain = (HumanPlayer) game.getCurrentPlayer();
        if (card instanceof WildCard) {
            CardColor[] pilihan = {CardColor.MERAH, CardColor.KUNING, CardColor.HIJAU, CardColor.BIRU};
            CardColor warna = (CardColor) JOptionPane.showInputDialog(this, "Pilih warna:", "Kartu Wild",
                    JOptionPane.PLAIN_MESSAGE, null, pilihan, pilihan[0]);
            if (warna == null) return;
            pemain.setChosenColor(warna);
        }
        pemain.setSelectedCard(card);
        int sebelum = pemain.getHandSize();
        Card dipilih = pemain.chooseCard(game.getTopCard(), game.getActiveColor());
        if (!game.playCard(pemain, dipilih)) {
            JOptionPane.showMessageDialog(this, "Kartu ini tidak bisa dimainkan.");
            return;
        }
        if (sebelum == 2 && pemain.getHandSize() == 3) {
            JOptionPane.showMessageDialog(this, "Kamu lupa menekan UNO! Ambil 2 kartu.");
        }
        lanjut();
    }

    public void onDeckClicked() {
        if (game.isGameOver() || game.isPaused() || !(game.getCurrentPlayer() instanceof HumanPlayer)) return;
        game.drawCard(game.getCurrentPlayer());
        lanjut();
    }

    private void lanjut() {
        frame.refreshView();
        if (game.isGameOver()) {
            frame.saveResult();
        } else {
            frame.runBotTurn();
        }
    }

    private JPanel panelBening(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(20, 90, 50));   // warna meja
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == tombolUno) {
            if (game.isPaused()) return;
            game.getPlayers().get(0).sayUno();
            labelGiliran.setText(labelGiliran.getText() + "    UNO!");
        } else if (e.getSource() == tombolPause) {
            game.setPaused(!game.isPaused());   // tekan sekali jeda, tekan lagi lanjut
            updateBoard();
        } else if (e.getSource() == tombolKeluar) {
            boolean jedaSebelumnya = game.isPaused();
            game.setPaused(true);   // bot berhenti selama dialog terbuka
            int jawab = JOptionPane.showConfirmDialog(this,
                    "Yakin keluar dari pertandingan? Hasil pertandingan ini tidak disimpan.",
                    "Keluar Pertandingan", JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.YES_OPTION) {
                game.stop();
                frame.showPage("MENU");
            } else {
                game.setPaused(jedaSebelumnya);
                updateBoard();
            }
        }
    }
}
