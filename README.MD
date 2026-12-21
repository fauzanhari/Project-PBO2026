# UNO Game

Aplikasi desktop permainan kartu UNO berbasis Java Swing dan MySQL. Satu pemain melawan 1 sampai 3 bot. Pemain bisa masuk dengan akun atau bermain sebagai tamu, lalu skor dan riwayat pertandingan disimpan ke database.

## Kebutuhan

- JDK 8 atau lebih baru
- MySQL, misalnya lewat XAMPP
- MySQL Connector/J (lihat `lib/BACA_INI.txt`)

## Cara Menjalankan

1. Nyalakan MySQL, lalu jalankan `database/uno_game.sql` di phpMyAdmin atau MySQL Workbench.
2. Buka `src/DatabaseConnection.java`, lalu sesuaikan `USER` dan `PASSWORD` dengan MySQL di laptop masing-masing. Bawaan XAMPP adalah `root` dengan password kosong.
3. Salin file `mysql-connector-j-x.x.x.jar` ke folder `lib`.
4. Jalankan `run.bat` di Windows atau `run.sh` di Linux dan macOS.

Kalau memakai NetBeans atau IntelliJ, buat project baru dari folder `src`, tambahkan file jar dari folder `lib` ke Libraries, dan pastikan working directory adalah folder utama project ini. Program memuat gambar kartu dari `assets/cards/...` dengan path relatif, jadi gambar tidak akan muncul bila program dijalankan dari folder lain.

Tanpa MySQL, permainan tetap bisa dimainkan lewat tombol **Main sebagai Tamu**. Hanya login, daftar, leaderboard, dan penyimpanan skor yang tidak berjalan.

## Cara Bermain

- Pilih jumlah bot di menu, lalu tekan **Mulai Permainan**.
- Kartu yang bisa dimainkan diberi bingkai oranye. Klik kartu untuk memainkannya.
- Bila tidak ada kartu yang cocok, klik tumpukan kartu tertutup untuk mengambil satu kartu. Giliran langsung berpindah setelah mengambil kartu.
- Saat memainkan kartu Wild, pilih warna baru di dialog yang muncul.
- Tekan tombol **UNO!** sebelum memainkan kartu kedua terakhir. Bila lupa, pemain mengambil 2 kartu sebagai sanksi.
- Pemenang mendapat poin dari sisa kartu lawan: kartu angka sesuai angkanya, kartu aksi 20, dan kartu Wild 50.

## Struktur Folder

| Folder | Isi |
| --- | --- |
| `src` | 26 file Java |
| `assets` | Gambar kartu UNO, meja, dan latar (Card Asset Pack karya natomarcacini, lisensi CC0) |
| `database` | Skrip SQL untuk membuat database `uno_game` |
| `lib` | Tempat file driver MySQL Connector/J |
| `docs` | Class diagram, ERD, dan use case (`.drawio`) serta dokumen pembagian tugas (`.docx`) |

## Pembagian File

| Anggota | Modul | File |
| --- | --- | --- |
| Anggota 1 | Kartu dan Penyimpanan Hasil | CardColor, ActionType, Playable, Scorable, Card, NumberCard, ActionCard, WildCard, Deck, CardView, MatchDAO |
| Anggota 2 | Pemain dan Jalannya Permainan | Main, Game, Player, HumanPlayer, BotPlayer, BoardPanel, BotTurnWorker |
| Anggota 3 | Akun dan Halaman | DatabaseConnection, UserDAO, SaveMatchWorker, GameFrame, LoginPanel, MenuPanel, LeaderboardPanel, Theme, skrip SQL |

## Catatan Teknis

- Password disimpan sebagai hash SHA-256 memakai `MessageDigest` bawaan Java.
- Giliran bot dan penyimpanan skor berjalan di `SwingWorker` agar tampilan tidak macet.
- Semua query memakai `PreparedStatement`.
- Nama halaman CardLayout: `LOGIN`, `MENU`, `BOARD`, `LEADERBOARD`.
