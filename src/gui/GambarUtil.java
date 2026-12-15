package gui;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/** Memuat gambar dari folder "gambar/" (di folder project). */
public class GambarUtil {
    public static final String FOLDER = "gambar";

    /** Cari file; kalau ekstensi beda (mis. .jpg vs .png) tetap dicoba. */
    public static File cari(String nama) {
        if (nama == null || nama.trim().isEmpty()) return null;
        File f = new File(FOLDER, nama.trim());
        if (f.isFile()) return f;
        String dasar = nama.contains(".") ? nama.substring(0, nama.lastIndexOf('.')) : nama;
        for (String ext : new String[]{".png", ".jpg", ".jpeg", ".gif"}) {
            File g = new File(FOLDER, dasar + ext);
            if (g.isFile()) return g;
        }
        return null;
    }

    /** Muat & skalakan gambar (proporsional). Return null kalau tidak ada. */
    public static ImageIcon muat(String nama, int maxW, int maxH) {
        File f = cari(nama);
        if (f == null) return null;
        try {
            BufferedImage img = ImageIO.read(f);
            if (img == null) return null;
            double skala = Math.min((double) maxW / img.getWidth(), (double) maxH / img.getHeight());
            int w = Math.max(1, (int) (img.getWidth() * skala));
            int h = Math.max(1, (int) (img.getHeight() * skala));
            return new ImageIcon(img.getScaledInstance(w, h, Image.SCALE_SMOOTH));
        } catch (Exception e) {
            return null;
        }
    }
}
