Pertanyaan Refleksi P12

1. Karena `BukuController` hanya bergantung pada interface `BukuDao`, bukan kelas implementasinya. Saat berpindah penyimpanan, cukup mengganti objek DAO yang dibuat di `AplikasiBuku` dari `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoJdbc()`.

2. Interface `BukuDao` tidak bergantung pada `SQLException` milik JDBC dan tidak perlu menulis `throws SQLException` pada setiap method. Karena `DataAksesException` bersifat unchecked, kegagalan database dapat ditangkap di satu tempat saja yaitu `BukuController.jalankan()`.

3. Agar pengguna mendapat pesan yang lebih ramah dan dialog dapat dibuka kembali dengan isian sebelumnya tanpa harus mengetik ulang. Constraint `UNIQUE` di MySQL tetap dibutuhkan sebagai pengaman terakhir.

4. Kelas utama yang perlu diuji ulang adalah `BukuDaoJdbc`, terutama query SQL, `isiParameter()`, dan `keBuku()`. Jika perubahan kolom ikut memengaruhi data yang ditampilkan atau diisi, `Buku`, `BukuTableModel`, `DialogBuku`, dan `PanelBuku` juga perlu disesuaikan dan diuji ulang.

5. Pekerjaan dapat dibagi per lapisan atau per tabel, misalnya satu anggota menyiapkan `Database`, model, dan DAO JDBC, sedangkan anggota lain menyusun view dan controller memakai DAO memori terlebih dahulu. Setelah keduanya selesai, bagian-bagian tersebut digabungkan melalui interface DAO.
