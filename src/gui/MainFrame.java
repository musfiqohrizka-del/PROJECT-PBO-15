package gui;

import java.awt.BorderLayout;
import javax.swing.*;
import model.Pengguna;

public class MainFrame extends JFrame {
    private final JPanel root = new JPanel(new BorderLayout());
    private Pengguna penggunaAktif;

    public MainFrame() {
        super("Pilah Sampah - Game Edukasi");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(960, 740);   
        setLocationRelativeTo(null);
        setContentPane(root);
        keLogin();
    }

    public void ganti(JPanel panel) {
        root.removeAll();
        root.add(panel, BorderLayout.CENTER);
        root.revalidate();
        root.repaint();
    }

    public void keLogin() {
        penggunaAktif = null;
        ganti(new LoginPanel(this));
    }

    /** Polymorphism: menu yang tampil tergantung tipe objek penggunaAktif. */
    public void keMenu() {
        ganti(penggunaAktif.tampilkanMenu(this));
    }

    public void setPenggunaAktif(Pengguna p) { this.penggunaAktif = p; }
    public Pengguna getPenggunaAktif() { return penggunaAktif; }
}
