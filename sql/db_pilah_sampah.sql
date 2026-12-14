-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 14, 2026 at 09:22 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_pilah_sampah`
--

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `id` int NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(64) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `role` enum('PEMAIN','ADMIN') NOT NULL DEFAULT 'PEMAIN'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`id`, `username`, `password`, `nama`, `role`) VALUES
(1, 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Administrator', 'ADMIN'),
(2, 'pemain', '990fbd585e638a162947265ab6ff477c52fb9bcd153f9cacc0c59c7d4b4b0dfc', 'Pemain Demo', 'PEMAIN');

-- --------------------------------------------------------

--
-- Table structure for table `sampah`
--

CREATE TABLE `sampah` (
  `id` int NOT NULL,
  `nama` varchar(100) NOT NULL,
  `kategori` enum('ORGANIK','ANORGANIK','B3') NOT NULL,
  `penjelasan` varchar(255) NOT NULL,
  `level` int NOT NULL DEFAULT '1',
  `gambar` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `sampah`
--

INSERT INTO `sampah` (`id`, `nama`, `kategori`, `penjelasan`, `level`, `gambar`) VALUES
(1, 'Kulit pisang', 'ORGANIK', 'Berasal dari tumbuhan dan mudah terurai, bisa jadi kompos.', 1, 'kulit_pisang.png'),
(2, 'Botol plastik', 'ANORGANIK', 'Plastik sulit terurai, tapi bisa didaur ulang.', 1, 'botol_plastik.png'),
(3, 'Baterai bekas', 'B3', 'Mengandung logam berat yang beracun bagi tanah dan air.', 1, 'baterai_bekas.png'),
(4, 'Sisa nasi', 'ORGANIK', 'Sisa makanan adalah sampah organik yang cepat membusuk.', 1, 'sisa_nasi.png'),
(5, 'Kaleng minuman', 'ANORGANIK', 'Logam tidak bisa terurai alami, bisa didaur ulang.', 1, 'kaleng_minuman.png'),
(6, 'Lampu neon bekas', 'B3', 'Mengandung merkuri yang berbahaya.', 1, 'lampu_neon_bekas.png'),
(7, 'Daun kering', 'ORGANIK', 'Bahan alami yang mudah terurai menjadi kompos.', 1, 'daun_kering.png'),
(8, 'Kantong plastik', 'ANORGANIK', 'Plastik butuh ratusan tahun untuk terurai.', 1, 'kantong_plastik.png'),
(9, 'Obat kedaluwarsa', 'B3', 'Bahan kimia obat dapat mencemari lingkungan.', 1, 'obat_kedaluwarsa.png'),
(10, 'Kulit jeruk', 'ORGANIK', 'Sisa buah termasuk organik dan bisa dikomposkan.', 1, 'kulit_jeruk.png'),
(11, 'Ampas kopi', 'ORGANIK', 'Sisa minuman dari bahan alami, bagus untuk pupuk.', 2, 'ampas_kopi.png'),
(12, 'Kardus bekas', 'ANORGANIK', 'Kertas/kardus dikelompokkan anorganik karena didaur ulang industri.', 2, 'kardus_bekas.png'),
(13, 'Pecahan kaca', 'ANORGANIK', 'Kaca tidak terurai dan bisa didaur ulang.', 2, 'pecahan_kaca.png'),
(14, 'Aki bekas', 'B3', 'Mengandung asam sulfat dan timbal.', 2, 'aki_bekas.png'),
(15, 'Tulang ayam', 'ORGANIK', 'Sisa hewani yang bisa terurai.', 2, 'tulang_ayam.png'),
(16, 'Cat tembok sisa', 'B3', 'Mengandung pelarut kimia berbahaya.', 2, 'cat_tembok_sisa.png'),
(17, 'Styrofoam', 'ANORGANIK', 'Sangat sulit terurai dan sulit didaur ulang.', 2, 'styrofoam.png'),
(18, 'Sayuran busuk', 'ORGANIK', 'Bahan organik yang membusuk secara alami.', 2, 'sayuran_busuk.png'),
(19, 'Pestisida kemasan', 'B3', 'Racun kimia untuk hama, berbahaya bagi manusia dan lingkungan.', 2, 'pestisida_kemasan.png'),
(20, 'Karet ban bekas', 'ANORGANIK', 'Karet sintetis sulit terurai.', 2, 'karet_ban_bekas.png'),
(21, 'Termometer raksa', 'B3', 'Raksa sangat beracun jika pecah.', 3, 'termometer_raksa.png'),
(22, 'Cangkang telur', 'ORGANIK', 'Dapat terurai dan kaya kalsium untuk tanaman.', 3, 'cangkang_telur.png'),
(23, 'Kemasan sachet', 'ANORGANIK', 'Plastik berlapis aluminium, sulit didaur ulang.', 3, 'kemasan_sachet.png'),
(24, 'Tinta printer bekas', 'B3', 'Mengandung zat kimia dan logam berat.', 3, 'tinta_printer_bekas.png'),
(25, 'Serbuk gergaji', 'ORGANIK', 'Berasal dari kayu, bisa terurai.', 3, 'serbuk_gergaji.png'),
(26, 'Kaleng semprot (pylox)', 'B3', 'Bertekanan dan mengandung bahan kimia mudah terbakar.', 3, 'kaleng_semprot_pylox.png'),
(27, 'Kain perca sintetis', 'ANORGANIK', 'Serat sintetis tidak mudah terurai.', 3, 'kain_perca_sintetis.png'),
(28, 'Pembersih lantai kimia', 'B3', 'Mengandung bahan korosif dan beracun.', 3, 'pembersih_lantai_kimia.png'),
(29, 'Tempurung kelapa', 'ORGANIK', 'Bahan alami yang akhirnya terurai.', 3, 'tempurung_kelapa.png'),
(30, 'Mainan plastik rusak', 'ANORGANIK', 'Plastik keras, sulit terurai, dipilah ke daur ulang.', 3, 'mainan_plastik_rusak.png'),
(31, 'Kulit mangga', 'ORGANIK', 'Sisa buah dari tumbuhan, mudah terurai.', 1, 'kulit_mangga.png'),
(32, 'Botol kaca', 'ANORGANIK', 'Kaca tidak terurai alami, tapi bisa didaur ulang.', 1, 'botol_kaca.png'),
(33, 'Racun tikus', 'B3', 'Mengandung racun berbahaya bagi manusia dan hewan.', 1, 'racun_tikus.png'),
(34, 'Ranting pohon', 'ORGANIK', 'Berasal dari tumbuhan dan mudah terurai.', 1, 'ranting_pohon.png'),
(35, 'Sedotan plastik', 'ANORGANIK', 'Plastik sulit terurai dan mencemari laut.', 1, 'sedotan_plastik.png'),
(36, 'Ampas teh', 'ORGANIK', 'Sisa seduhan daun teh, mudah terurai.', 2, 'ampas_teh.png'),
(37, 'Cairan pembasmi serangga', 'B3', 'Mengandung insektisida yang beracun.', 2, 'cairan_pembasmi_serangga.png'),
(38, 'Kemasan mi instan', 'ANORGANIK', 'Plastik berlapis, sulit terurai.', 2, 'kemasan_mi_instan.png'),
(39, 'Kotoran hewan ternak', 'ORGANIK', 'Bahan alami yang bisa jadi pupuk kandang.', 2, 'kotoran_hewan_ternak.png'),
(40, 'Kabel bekas', 'ANORGANIK', 'Logam dan plastik, sulit terurai.', 2, 'kabel_bekas.png'),
(41, 'Cairan pemutih', 'B3', 'Bahan kimia korosif dan berbahaya.', 3, 'cairan_pemutih.png'),
(42, 'Jerami', 'ORGANIK', 'Batang padi kering yang mudah terurai.', 3, 'jerami.png'),
(43, 'Kemasan tetra pak', 'ANORGANIK', 'Lapisan kertas, plastik, dan aluminium; sulit terurai.', 3, 'kemasan_tetra_pak.png'),
(44, 'Ampas tebu', 'ORGANIK', 'Sisa perasan tebu, bahan alami yang terurai.', 3, 'ampas_tebu.png'),
(45, 'Cairan thinner', 'B3', 'Pelarut kimia mudah terbakar dan beracun.', 3, 'cairan_thinner.png');

-- --------------------------------------------------------

--
-- Table structure for table `skor`
--

CREATE TABLE `skor` (
  `id` int NOT NULL,
  `pengguna_id` int NOT NULL,
  `skor` int NOT NULL,
  `benar` int NOT NULL,
  `salah` int NOT NULL,
  `level` int NOT NULL,
  `waktu` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `skor`
--

INSERT INTO `skor` (`id`, `pengguna_id`, `skor`, `benar`, `salah`, `level`, `waktu`) VALUES
(1, 2, 80, 8, 2, 1, '2026-12-08 12:01:35'),
(2, 2, 70, 7, 3, 1, '2026-12-09 08:30:24'),
(3, 2, 10, 1, 0, 1, '2026-12-09 09:48:17'),
(4, 2, 70, 7, 3, 1, '2026-12-09 09:49:04'),
(5, 2, 0, 0, 0, 1, '2026-12-09 09:53:01'),
(6, 2, 0, 0, 0, 1, '2026-12-09 09:54:28'),
(7, 2, 0, 0, 0, 1, '2026-12-09 09:58:57'),
(8, 2, 90, 9, 1, 1, '2026-12-12 13:08:00'),
(9, 2, 40, 4, 1, 1, '2026-12-12 14:13:32'),
(10, 2, 40, 4, 1, 1, '2026-12-12 14:31:35'),
(11, 2, 50, 5, 0, 2, '2026-12-12 14:32:04'),
(12, 2, 30, 3, 3, 3, '2026-12-12 14:32:26');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `sampah`
--
ALTER TABLE `sampah`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `skor`
--
ALTER TABLE `skor`
  ADD PRIMARY KEY (`id`),
  ADD KEY `pengguna_id` (`pengguna_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `pengguna`
--
ALTER TABLE `pengguna`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `sampah`
--
ALTER TABLE `sampah`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=46;

--
-- AUTO_INCREMENT for table `skor`
--
ALTER TABLE `skor`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `skor`
--
ALTER TABLE `skor`
  ADD CONSTRAINT `skor_ibfk_1` FOREIGN KEY (`pengguna_id`) REFERENCES `pengguna` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
