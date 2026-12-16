package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;

/** Helper tampilan supaya semua panel konsisten. */
public class UI {
    public static final Color BG = new Color(232, 245, 233);
    public static final Color HIJAU = new Color(46, 125, 50);
    public static final Color BIRU = new Color(25, 118, 210);
    public static final Color ORANYE = new Color(239, 108, 0);
    public static final Color UNGU = new Color(123, 31, 162);
    public static final Color MERAH = new Color(198, 40, 40);
    public static final Color ABU = new Color(97, 97, 97);
    public static final Color GELAP = new Color(27, 60, 33);

    /** Tombol bulat + bayangan + efek hover. */
    private static class TombolBulat extends JButton {
        private boolean hover = false;

        TombolBulat(String teks, Color warna, ActionListener aksi) {
            super(teks);
            setBackground(warna);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 16));
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(12, 20, 12, 20));
            if (aksi != null) addActionListener(aksi);
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color c = getBackground();
            if (!isEnabled()) c = new Color(176, 190, 197);
            else if (getModel().isPressed()) c = c.darker().darker();
            else if (hover) c = c.darker();
            g2.setColor(new Color(0, 0, 0, 40));
            g2.fillRoundRect(2, 4, getWidth() - 4, getHeight() - 4, 22, 22);
            g2.setColor(c);
            g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 22, 22);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static JButton tombol(String teks, Color warna, ActionListener aksi) {
        return new TombolBulat(teks, warna, aksi);
    }
    /** Tombol besar dengan ikon di atas dan teks di bawah. */
    public static JButton ubin(String teks, Icon ikon, Color warna, ActionListener aksi) {
        JButton b = new TombolBulat(teks, warna, aksi);
        b.setIcon(ikon);
        b.setVerticalTextPosition(SwingConstants.BOTTOM);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setIconTextGap(8);
        b.setFont(new Font("SansSerif", Font.BOLD, 16));
        return b;
    }

    public static JLabel judul(String teks) {
        JLabel l = new JLabel(teks, SwingConstants.CENTER);
        l.setFont(new Font("SansSerif", Font.BOLD, 30));
        l.setForeground(new Color(27, 94, 32));
        return l;
    }

    public static JPanel panelDasar() {
        JPanel p = new LatarPanel();
        p.setLayout(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(20, 30, 20, 30));
        return p;
    }

    /** Kartu putih dengan sudut membulat dan bayangan. */
    public static JPanel kartu(LayoutManager lm) {
        JPanel p = new JPanel(lm) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 25));
                g2.fillRoundRect(3, 5, getWidth() - 6, getHeight() - 6, 30, 30);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 6, 30, 30);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(12, 16, 18, 22));
        return p;
    }

    public static void stilTabel(JTable t) {
        t.setRowHeight(30);
        t.setFont(new Font("SansSerif", Font.PLAIN, 15));
        t.setGridColor(new Color(200, 230, 201));
        t.setSelectionBackground(new Color(165, 214, 167));
        t.setSelectionForeground(Color.BLACK);
        JTableHeader h = t.getTableHeader();
        h.setFont(new Font("SansSerif", Font.BOLD, 15));
        h.setBackground(HIJAU);
        h.setForeground(Color.WHITE);
        h.setReorderingAllowed(false);
    }

    /** Menu: ilustrasi tong + judul, ubin 2 kolom, tombol terakhir (logout) di bawah. */
    public static JPanel buatMenu(String judul, String sub, JButton... tombol) {
        JPanel p = panelDasar();

        JPanel atas = new JPanel(new BorderLayout(0, 4));
        atas.setOpaque(false);
        atas.add(new JLabel(IkonUtil.tigaTong(180), SwingConstants.CENTER), BorderLayout.NORTH);
        atas.add(judul(judul), BorderLayout.CENTER);
        JLabel s = new JLabel(sub, SwingConstants.CENTER);
        s.setFont(new Font("SansSerif", Font.BOLD, 16));
        s.setForeground(GELAP);
        atas.add(s, BorderLayout.SOUTH);
        p.add(atas, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 2, 16, 16));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(10, 80, 10, 80));
        for (int i = 0; i < tombol.length - 1; i++) grid.add(tombol[i]);
        p.add(grid, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new GridLayout(1, 1));
        bawah.setOpaque(false);
        bawah.setBorder(new EmptyBorder(0, 250, 0, 250));
        bawah.add(tombol[tombol.length - 1]);
        p.add(bawah, BorderLayout.SOUTH);
        return p;
    }

    public static void error(Component parent, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(parent,
            "Terjadi kesalahan: " + e.getMessage() + "\nPastikan MySQL menyala & database sudah di-import.",
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}