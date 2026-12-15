package gui;

import java.awt.*;
import javax.swing.Icon;

/** Ikon & ilustrasi yang digambar lewat kode (tanpa file gambar). */
public class IkonUtil {

    private interface Lukis { void gambar(Graphics2D g); }

    private static Icon buat(final int lebar, final int tinggi, final double dw, final double dh, final Lukis lukis) {
        return new Icon() {
            @Override public int getIconWidth() { return lebar; }
            @Override public int getIconHeight() { return tinggi; }
            @Override public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);
                g2.scale(lebar / dw, tinggi / dh);
                lukis.gambar(g2);
                g2.dispose();
            }
        };
    }

    private static Icon kotak(int u, Lukis l) { return buat(u, u, 100, 100, l); }

    private static BasicStroke garis(float t) {
        return new BasicStroke(t, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    }

    private static void gambarTong(Graphics2D g, Color w) {
        g.setColor(new Color(0, 0, 0, 40));
        g.fillOval(18, 88, 64, 9);
        g.setColor(w.darker());
        g.fillRoundRect(40, 6, 20, 9, 5, 5);
        g.fillRoundRect(16, 12, 68, 12, 8, 8);
        g.setColor(w);
        g.fillPolygon(new int[]{22, 78, 72, 28}, new int[]{26, 26, 90, 90}, 4);
        g.setColor(new Color(0, 0, 0, 45));
        g.setStroke(garis(4f));
        g.drawLine(38, 36, 40, 82);
        g.drawLine(50, 36, 50, 82);
        g.drawLine(62, 36, 60, 82);
    }

    /** Satu tong sampah berwarna. */
    public static Icon tong(Color warna, int u) {
        return kotak(u, g -> gambarTong(g, warna));
    }

    /** Tiga tong: organik (hijau), anorganik (biru), B3 (merah). */
    public static Icon tigaTong(int lebar) {
        return buat(lebar, lebar / 3, 300, 100, g -> {
            gambarTong(g, UI.HIJAU);
            g.translate(100, 0);
            gambarTong(g, UI.BIRU);
            g.translate(100, 0);
            gambarTong(g, UI.MERAH);
        });
    }

    public static Icon mulai(int u) {
        return kotak(u, g -> {
            g.setColor(Color.WHITE);
            g.fillPolygon(new int[]{30, 30, 84}, new int[]{14, 86, 50}, 3);
        });
    }

    public static Icon piala(int u) {
        return kotak(u, g -> {
            g.setColor(new Color(255, 193, 7));
            g.fillRect(28, 14, 44, 16);
            g.fillArc(28, 4, 44, 50, 180, 180);
            g.setStroke(garis(5f));
            g.drawArc(16, 16, 24, 24, 90, 180);
            g.drawArc(60, 16, 24, 24, 270, 180);
            g.fillRect(45, 52, 10, 16);
            g.fillRoundRect(30, 68, 40, 12, 5, 5);
        });
    }

    public static Icon buku(int u) {
        return kotak(u, g -> {
            g.setColor(Color.WHITE);
            g.fillPolygon(new int[]{12, 48, 48, 12}, new int[]{26, 32, 82, 76}, 4);
            g.fillPolygon(new int[]{52, 88, 88, 52}, new int[]{32, 26, 76, 82}, 4);
            g.setColor(new Color(0, 0, 0, 60));
            g.setStroke(garis(3f));
            for (int i = 0; i < 4; i++) {
                g.drawLine(20, 40 + i * 10, 42, 44 + i * 10);
                g.drawLine(58, 44 + i * 10, 80, 40 + i * 10);
            }
        });
    }

    public static Icon profil(int u) {
        return kotak(u, g -> {
            g.setColor(Color.WHITE);
            g.fillOval(34, 12, 32, 32);
            g.fillArc(18, 52, 64, 64, 0, 180);
        });
    }

    public static Icon papan(int u) {
        return kotak(u, g -> {
            g.setColor(Color.WHITE);
            g.fillRoundRect(22, 16, 56, 72, 10, 10);
            g.setColor(new Color(0, 0, 0, 90));
            g.fillRoundRect(38, 8, 24, 14, 6, 6);
            g.setStroke(garis(4f));
            g.setColor(new Color(0, 0, 0, 60));
            g.drawLine(34, 44, 66, 44);
            g.drawLine(34, 58, 66, 58);
            g.drawLine(34, 72, 56, 72);
        });
    }

    public static Icon gembok(int u) {
        return kotak(u, g -> {
            g.setColor(Color.WHITE);
            g.setStroke(garis(9f));
            g.drawArc(32, 12, 36, 44, 0, 180);
            g.fillRoundRect(22, 44, 56, 42, 12, 12);
            g.setColor(new Color(0, 0, 0, 110));
            g.fillOval(45, 58, 10, 10);
            g.fillRect(48, 64, 4, 12);
        });
    }

    public static Icon centang(int u) {
        return kotak(u, g -> {
            g.setColor(new Color(46, 125, 50));
            g.fillOval(4, 4, 92, 92);
            g.setColor(Color.WHITE);
            g.setStroke(garis(12f));
            g.drawPolyline(new int[]{28, 44, 74}, new int[]{52, 68, 34}, 3);
        });
    }

    public static Icon silang(int u) {
        return kotak(u, g -> {
            g.setColor(new Color(198, 40, 40));
            g.fillOval(4, 4, 92, 92);
            g.setColor(Color.WHITE);
            g.setStroke(garis(12f));
            g.drawLine(32, 32, 68, 68);
            g.drawLine(68, 32, 32, 68);
        });
    }
}
