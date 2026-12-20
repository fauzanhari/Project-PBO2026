import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LeaderboardPanel extends JPanel implements ActionListener {
    private GameFrame frame;
    private JTable tabel = new JTable();
    private JButton tombolKembali = new JButton("Kembali");
    private JButton tombolRiwayat = new JButton("Riwayat Saya");

    public LeaderboardPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel judul = new JLabel("Peringkat Pemain", SwingConstants.CENTER);
        judul.setFont(Theme.JUDUL);
        add(judul, BorderLayout.NORTH);

        tabel.setFont(Theme.NORMAL);
        tabel.setRowHeight(26);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel bawah = new JPanel();
        for (JButton b : new JButton[] { tombolRiwayat, tombolKembali }) {
            b.setFont(Theme.TOMBOL);
            b.addActionListener(this);
            bawah.add(b);
        }
        add(bawah, BorderLayout.SOUTH);
    }

    public void loadData() {
        DefaultTableModel model = new DefaultTableModel(new String[] { "Username", "Menang", "Total Skor" }, 0);
        for (Object[] baris : new MatchDAO().getLeaderboard()) {
            model.addRow(baris);
        }
        tabel.setModel(model);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == tombolKembali) {
            frame.showPage("MENU");
        } else if (e.getSource() == tombolRiwayat) {
            Integer id = frame.getCurrentUserId();
            if (id == null) {
                JOptionPane.showMessageDialog(this, "Riwayat hanya tersedia untuk pengguna terdaftar.");
                return;
            }
            DefaultTableModel model = new DefaultTableModel(new String[] { "Waktu", "Jumlah Bot", "Skor", "Hasil" }, 0);
            for (Object[] baris : new MatchDAO().getHistory(id)) {
                model.addRow(baris);
            }
            tabel.setModel(model);
        }
    }
}
