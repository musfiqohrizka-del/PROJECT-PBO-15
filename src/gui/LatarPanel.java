package gui;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;

/** Latar bergambar: langit, matahari, awan bergerak, bukit, pohon. */
public class LatarPanel extends JPanel {
    private static BufferedImage latarKustom;
    private static boolean sudahCoba = false;
    private double geser = 0;
    private Timer animasi;

    /** Kalau ada gambar/latar.png (atau .jpg), pakai itu sebagai latar. */
    private static BufferedImage ambilLatar() {
        if (!sudahCoba) {
            sudahCoba = true;
            try {
                File f = GambarUtil.cari("latar");
                if (f != null) latarKustom = ImageIO.read(f);
            } catch (Exception e) {
                latarKustom = null;
            }
        }
        return latarKustom;
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (animasi == null) {
            animasi = new Timer(50, e -> {
                geser += 0.5;
                repaint();
            });
        }
        animasi.start();
    }

    @Override
    public void removeNotify() {
        if (animasi != null) animasi.stop();
        super.removeNotify();
    }

    private void awan(Graphics2D g, int x, int y, double s) {
        g.setColor(new Color(255, 255, 255, 220));
        g.fillOval(x, y + (int) (14 * s), (int) (60 * s), (int) (30 * s));
        g.fillOval(x + (int) (20 * s), y, (int) (50 * s), (int) (40 * s));
        g.fillOval(x + (int) (45 * s), y + (int) (10 * s), (int) (60 * s), (int) (32 * s));
    }

    private void pohon(Graphics2D g, int x, int dasar, double s) {
        g.setColor(new Color(121, 85, 72));
        g.fillRect(x - (int) (6 * s), dasar - (int) (50 * s), (int) (12 * s), (int) (50 * s));
        g.setColor(new Color(56, 142, 60));
        g.fillOval(x - (int) (32 * s), dasar - (int) (105 * s), (int) (64 * s), (int) (64 * s));
        g.setColor(new Color(76, 175, 80));
        g.fillOval(x - (int) (22 * s), dasar - (int) (125 * s), (int) (44 * s), (int) (44 * s));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();

        BufferedImage img = ambilLatar();
        if (img != null) {
            double s = Math.max((double) w / img.getWidth(), (double) h / img.getHeight());
            int iw = (int) (img.getWidth() * s), ih = (int) (img.getHeight() * s);
            g2.drawImage(img, (w - iw) / 2, (h - ih) / 2, iw, ih, null);
            g2.setColor(new Color(255, 255, 255, 80));
            g2.fillRect(0, 0, w, h);
        } else {
            g2.setPaint(new GradientPaint(0, 0, new Color(129, 212, 250), 0, h, new Color(225, 245, 254)));
            g2.fillRect(0, 0, w, h);

            g2.setColor(new Color(255, 241, 118, 90));
            g2.fillOval(w - 175, 5, 130, 130);
            g2.setColor(new Color(255, 235, 59));
            g2.fillOval(w - 155, 25, 90, 90);

            awan(g2, (int) ((geser + 100) % (w + 260)) - 130, 40, 1.0);
            awan(g2, (int) ((geser * 0.6 + 500) % (w + 260)) - 130, 110, 0.7);
            awan(g2, (int) ((geser * 0.8 + 800) % (w + 260)) - 130, 70, 0.9);

            g2.setColor(new Color(165, 214, 167));
            g2.fillOval(-w / 4, h - 190, w, 400);
            g2.setColor(new Color(102, 187, 106));
            g2.fillOval(w / 3, h - 140, w, 400);
            g2.setColor(new Color(76, 175, 80));
            g2.fillRect(0, h - 40, w, 40);

            pohon(g2, 55, h - 40, 1.0);
            pohon(g2, 120, h - 45, 0.7);
            pohon(g2, w - 70, h - 40, 1.1);
        }
        g2.dispose();
    }
}