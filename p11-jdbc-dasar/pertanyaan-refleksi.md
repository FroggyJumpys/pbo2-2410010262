Pertanyaan Refleksi P11

1. `executeQuery()` dipakai untuk perintah `SELECT` dan mengembalikan `ResultSet` berisi baris hasil query. `executeUpdate()` dipakai untuk perintah `INSERT`, `UPDATE`, dan `DELETE`, lalu mengembalikan angka `int` berupa jumlah baris yang terpengaruh.

2. Nomor parameter mengikuti aturan JDBC dan menunjukkan urutan tanda tanya (`?`) di dalam teks SQL dari kiri ke kanan. Nomor tersebut tidak mengikuti posisi kolom tabel karena query dapat memilih sebagian kolom atau mengurutkannya secara bebas.

3. Pada penggabungan `String` biasa, tanda petik satu menutup teks username `'admin'`, lalu `-- ` dianggap komentar SQL di MySQL sehingga pemeriksaan `password_hash` diabaikan. Akibatnya query hanya memeriksa username dan login bisa tembus tanpa kata sandi yang benar.

4. Koneksi ke server MySQL akan menumpuk dan menghabiskan batas koneksi maksimum. Lama-kelamaan MySQL menolak koneksi baru sehingga aplikasi gagal mengakses database.

5. Agar kata sandi dan detail koneksi tidak ikut tersebar atau terunggah ke GitHub. Selain itu, konfigurasi jadi mudah disesuaikan di komputer lain tanpa harus mengubah dan mengompilasi ulang kode sumber.
