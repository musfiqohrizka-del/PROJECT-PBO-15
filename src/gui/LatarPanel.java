// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanduanPanel extends JPanel {
   public PanduanPanel(MainFrame var1) {
      this.setLayout(new BorderLayout(10, 10));
      this.setBackground(UI.BG);
      this.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
      this.add(UI.judul("Panduan Memilah Sampah"), "North");
      JPanel var2 = new JPanel(new GridLayout(3, 1, 10, 10));
      var2.setOpaque(false);
      var2.add(this.kartu("ORGANIK", UI.HIJAU, "Berasal dari makhluk hidup & mudah terurai.<br>Contoh: kulit pisang, sisa nasi, daun kering.<br>Tempat sampah: hijau."));
      var2.add(this.kartu("ANORGANIK", UI.BIRU, "Sulit terurai, banyak yang bisa didaur ulang.<br>Contoh: botol plastik, kaleng, kaca, kardus.<br>Tempat sampah: kuning/biru."));
      var2.add(this.kartu("B3 (Bahan Berbahaya & Beracun)", UI.MERAH, "Mengandung zat berbahaya bagi manusia & lingkungan.<br>Contoh: baterai, lampu neon, obat kedaluwarsa, pestisida.<br>Tempat sampah: merah (jangan dicampur)."));
      this.add(var2, "Center");
      this.add(UI.tombol("Kembali", UI.HIJAU, (var1x) -> var1.keMenu()), "South");
   }

   private JPanel kartu(String var1, Color var2, String var3) {
      JPanel var4 = new JPanel(new BorderLayout(10, 5));
      var4.setBackground(Color.WHITE);
      var4.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 10, 0, 0, var2), BorderFactory.createEmptyBorder(10, 15, 10, 15)));
      JLabel var5 = new JLabel(var1);
      var5.setFont(new Font("SansSerif", 1, 20));
      var5.setForeground(var2);
      var4.add(var5, "North");
      JLabel var6 = new JLabel("<html>" + var3 + "</html>");
      var6.setFont(new Font("SansSerif", 0, 15));
      var4.add(var6, "Center");
      return var4;
   }
}
