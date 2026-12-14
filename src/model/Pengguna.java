package model;

import gui.MainFrame;
import javax.swing.JPanel;

/** INHERITANCE: class induk Pengguna. */
public abstract class Pengguna {
    protected int id;
    protected String username;
    protected String nama;

    public Pengguna(int id, String username, String nama) {
        this.id = id;
        this.username = username;
        this.nama = nama;
    }

    public abstract String getRole();

    /** POLYMORPHISM: tiap subclass menampilkan menu yang berbeda. */
    public abstract JPanel tampilkanMenu(MainFrame frame);

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getNama() { return nama; }
}
