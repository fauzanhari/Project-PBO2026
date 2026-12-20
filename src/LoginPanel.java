import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LoginPanel extends JPanel implements ActionListener {
    private GameFrame frame;
    private JTextField fieldUsername = new JTextField(18);
    private JPasswordField fieldPassword = new JPasswordField(18);
    private JButton tombolLogin = new JButton("Login");
    private JButton tombolDaftar = new JButton("Daftar");
    private JButton tombolTamu = new JButton("Main sebagai Tamu");

    public LoginPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
        setBackground(Theme.HIJAU.darker().darker());

        JPanel kotak = new JPanel(new GridLayout(0, 1, 8, 8));
        kotak.setBackground(Color.WHITE);
        kotak.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));

        JLabel judul = new JLabel("UNO Game", SwingConstants.CENTER);
        judul.setFont(Theme.JUDUL);
        judul.setForeground(Theme.MERAH);
        kotak.add(judul);
        kotak.add(new JLabel("Username"));
        kotak.add(fieldUsername);
        kotak.add(new JLabel("Password"));
        kotak.add(fieldPassword);

        JPanel baris = new JPanel(new GridLayout(1, 2, 8, 0));
        baris.setOpaque(false);
        baris.add(tombolLogin);
        baris.add(tombolDaftar);
        kotak.add(baris);
        kotak.add(tombolTamu);

        for (JButton b : new JButton[] { tombolLogin, tombolDaftar, tombolTamu }) {
            b.setFont(Theme.TOMBOL);
            b.addActionListener(this);
        }
        add(kotak);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = fieldUsername.getText().trim();
        String password = new String(fieldPassword.getPassword());

        if (e.getSource() == tombolLogin) {
            Integer id = new UserDAO().login(username, password);
            if (id != null) {
                frame.setCurrentUser(id, username);
                fieldPassword.setText("");
                frame.showPage("MENU");
            } else {
                JOptionPane.showMessageDialog(this, "Username atau password salah, atau database belum terhubung.");
            }
        } else if (e.getSource() == tombolDaftar) {
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.");
            } else if (new UserDAO().register(username, password)) {
                JOptionPane.showMessageDialog(this, "Pendaftaran berhasil, silakan login.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Pendaftaran gagal. Username sudah dipakai atau database belum terhubung.");
            }
        } else if (e.getSource() == tombolTamu) {
            frame.setCurrentUser(null, "Tamu");
            frame.showPage("MENU");
        }
    }
}
