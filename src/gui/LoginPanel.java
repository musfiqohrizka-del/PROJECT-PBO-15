package gui;

import db.PenggunaDAO;
import java.awt.*;
import javax.swing.*;
import model.Pengguna;

public class LoginPanel extends LatarPanel {
    private final MainFrame frame;
    private final JTextField tfUser = new JTextField(18);
    private final JPasswordField pfPass = new JPasswordField(18);

    public LoginPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());

        Font isian = new Font("SansSerif", Font.PLAIN, 15);
        tfUser.setFont(isian);
        pfPass.setFont(isian);
        tfUser.setPreferredSize(new Dimension(220, 34));
        pfPass.setPreferredSize(new Dimension(220, 34));

        JPanel kartu = UI.kartu(new BorderLayout(20, 0));
        kartu.setPreferredSize(new Dimension(740, 420));

        JPanel kiri = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(67, 160, 71), 0, getHeight(), new Color(27, 94, 32)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 26, 26);
                g2.dispose();
            }
        };
        kiri.setOpaque(false);
        kiri.setPreferredSize(new Dimension(290, 100));
        GridBagConstraints k = new GridBagConstraints();
        k.gridx = 0;
        k.insets = new Insets(6, 10, 6, 10);
        k.gridy = 0;
        kiri.add(new JLabel(IkonUtil.tigaTong(210)), k);
        JLabel t = new JLabel("PilahYuk!");
        t.setFont(new Font("SansSerif", Font.BOLD, 30));
        t.setForeground(Color.WHITE);
        k.gridy = 1;
        kiri.add(t, k);
        JLabel st = new JLabel("Belajar membedakan");
        st.setFont(new Font("SansSerif", Font.PLAIN, 15));
        st.setForeground(Color.WHITE);
        k.gridy = 2;
        kiri.add(st, k);

        JLabel st2 = new JLabel("Organik, Anorganik, dan B3");
        st2.setFont(new Font("SansSerif", Font.PLAIN, 15));
        st2.setForeground(Color.WHITE);
        k.gridy = 3;
        kiri.add(st2, k);
        kartu.add(kiri, BorderLayout.WEST);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;
        g.weightx = 1;
        JLabel sel = new JLabel("Selamat Datang!");
        sel.setFont(new Font("SansSerif", Font.BOLD, 24));
        sel.setForeground(UI.HIJAU);
        g.gridy = 0; form.add(sel, g);
        g.gridy = 1; form.add(new JLabel("Username"), g);
        g.gridy = 2; form.add(tfUser, g);
        g.gridy = 3; form.add(new JLabel("Password"), g);
        g.gridy = 4; form.add(pfPass, g);
        g.gridy = 5; form.add(UI.tombol("Login", UI.HIJAU, e -> login()), g);
        g.gridy = 6; form.add(UI.tombol("Daftar Akun Baru", UI.BIRU, e -> daftar()), g);
        kartu.add(form, BorderLayout.CENTER);

        add(kartu);
        pfPass.addActionListener(e -> login());
    }

    private void login() {
        try {
            Pengguna p = PenggunaDAO.login(tfUser.getText().trim(), new String(pfPass.getPassword()));
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Username atau password salah.", "Login Gagal",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            frame.setPenggunaAktif(p);
            frame.keMenu();
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }

    private void daftar() {
        JTextField nama = new JTextField();
        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        Object[] form = {"Nama lengkap:", nama, "Username:", user, "Password:", pass};
        int ok = JOptionPane.showConfirmDialog(this, form, "Daftar Akun", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) return;

        String n = nama.getText().trim(), u = user.getText().trim(), pw = new String(pass.getPassword());
        if (n.isEmpty() || u.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi.");
            return;
        }
        try {
            if (PenggunaDAO.daftar(u, pw, n))
                JOptionPane.showMessageDialog(this, "Pendaftaran berhasil! Silakan login.");
            else
                JOptionPane.showMessageDialog(this, "Username sudah dipakai.");
        } catch (Exception ex) {
            UI.error(this, ex);
        }
    }
}