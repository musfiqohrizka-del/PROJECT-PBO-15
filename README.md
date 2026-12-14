# Pilah Sampah - Game Edukasi (Java Swing + MySQL)

## Setup
1. Jalankan MySQL, import `sql/database.sql` (phpMyAdmin / `mysql -u root < sql/database.sql`).
2. Ubah USER & PASS di `src/db/Koneksi.java` kalau perlu.
3. Download MySQL Connector/J (file .jar), taruh di folder `lib/`.
4. Compile & run:

   Windows:
   javac -encoding UTF-8 -cp "lib/*" -d out src/Main.java src/model/*.java src/db/*.java src/gui/*.java
   java -cp "out;lib/*" Main

   Linux/Mac: ganti `;` jadi `:`

Di NetBeans/IntelliJ/Eclipse: buat project baru, copy folder src, tambahkan jar connector ke Libraries.

## Akun demo
- Admin  : admin / admin123
- Pemain : pemain / pemain123

## Pemetaan modul
- Inheritance : Pengguna -> Pemain, Admin
- Polymorphism: tampilkanMenu() (menu beda Pemain vs Admin)
- Abstract    : Sampah -> SampahOrganik, SampahAnorganik, SampahB3
- Interface   : DapatDinilai (diimplementasi SesiGame)
- GUI         : package gui (Swing)
- Thread      : gui/TimerWorker (SwingWorker)
- JDBC        : package db (MySQL)
