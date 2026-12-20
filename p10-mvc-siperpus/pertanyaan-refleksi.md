Pertanyaan Refleksi P10

1. Inheritance digambar dengan garis utuh berkepala segitiga kosong dan menunjukkan pewarisan dari superclass, misalnya `Buku` mewarisi `Koleksi`. Realization digambar dengan garis putus-putus berkepala segitiga kosong dan menunjukkan kelas mengimplementasikan interface, misalnya `BukuDaoMemori` mengimplementasikan `BukuDao`.

2. Agar `BukuController` hanya bergantung pada kontrak interface, bukan implementasi tertentu. Dengan begitu penyimpanan data dapat diganti dari `BukuDaoMemori` ke `BukuDaoJdbc` tanpa mengubah kode `BukuController` maupun view.

3. View tidak boleh memanggil DAO secara langsung, tidak boleh menyimpan logika bisnis atau pengelolaan data, dan tidak boleh mengatur alur kerja antar komponen.

4. Pada contoh domain SiPerpus, relasi terpenting adalah asosiasi `Anggota` dengan multiplicity `1` ke `Peminjaman` dengan multiplicity `0..*`, serta `Buku` (`1`) ke `Peminjaman` (`0..*`). Satu anggota dapat meminjam banyak buku dan satu buku dapat tercatat pada banyak transaksi peminjaman. Untuk topik kelompok, bagian ini dapat disesuaikan dengan domain masing-masing.

5. Cukup menambahkan kelas implementasi baru seperti `BukuDaoJdbc` yang mengimplementasikan `BukuDao`, lalu mengubah perakitan objek di `AplikasiBuku` agar memakai `BukuDaoJdbc`. Kelas `Buku`, `BukuDao`, `BukuController`, `PanelBuku`, `DialogBuku`, `JendelaBuku`, dan `BukuTableModel` tidak perlu diubah.
