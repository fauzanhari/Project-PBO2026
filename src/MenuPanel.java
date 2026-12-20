import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MenuPanel extends JPanel implements ActionListener {
    private GameFrame frame;
    private JComboBox<Integer> pilihanBot = new JComboBox<>(new Integer[] { 1, 2, 3 });
    private JButton tombolMulai = new JButton("Mulai Permainan");
    private JButton tombolPeringkat = new JButton("Peringkat");
    private JButton tombolKeluar = new JButton("Keluar");

    public MenuPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
        setBackground(Theme.HIJAU.darker().darker());

        JPanel kotak = new JPanel(new GridLayout(0, 1, 10, 10));
        kotak.setBackground(Color.WHITE);
        kotak.setBorder(BorderFactory.createEmptyBorder(24, 40, 24, 40));

        JLabel judul = new JLabel("Menu Utama", SwingConstants.CENTER);
        judul.setFont(Theme.JUDUL);
        kotak.add(judul);

        JPanel baris = new JPanel(new FlowLayout());
        baris.setOpaque(false);
        JLabel label = new JLabel("Jumlah bot:");
        label.setFont(Theme.NORMAL);
        baris.add(label);
        baris.add(pilihanBot);
        kotak.add(baris);

        for (JButton b : new JButton[] { tombolMulai, tombolPeringkat, tombolKeluar }) {
            b.setFont(Theme.TOMBOL);
            b.addActionListener(this);
            kotak.add(b);
        }
        add(kotak);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == tombolMulai) {
            frame.startGame((Integer) pilihanBot.getSelectedItem());
        } else if (e.getSource() == tombolPeringkat) {
            frame.showPage("LEADERBOARD");
        } else if (e.getSource() == tombolKeluar) {
            System.exit(0);
        }
    }
}
