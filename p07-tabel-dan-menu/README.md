Eksperimen Praktikum 5
1. Tabel tidak memperbarui tampilannya secara otomatis karena `fireTableRowsInserted()` digunakan untuk memberi informasi kepada `JTable` bahwa terdapat penambahan data. Jika method tersebut tidak dipanggil, tabel tidak mengetahui adanya perubahan pada model.

2. Nama yang ditampilkan dalam kotak konfirmasi adalah Budi Santoso. Hal ini terjadi karena baris Ahmad Fauzi pada tampilan memiliki indeks 1, sementara indeks baris tersebut di dalam model adalah 2.

3. Jendela utama tetap dapat dipilih walaupun dialog masih terbuka. Kontak belum langsung ditambahkan karena dialog bersifat nonmodal, sehingga `setVisible(true)` tidak menunggu hingga dialog ditutup.

4. Shortcut Ctrl+N masih dapat digunakan karena menu Tambah selalu dalam keadaan aktif. Sebaliknya, Ctrl+E dan Ctrl+D tidak berfungsi karena menu Ubah dan Hapus dinonaktifkan ketika tidak ada baris yang dipilih.

5. Pemanggilan `setAccelerator()` pada `hapusItem` diubah dari shortcut Ctrl+D menjadi tombol Delete yang digunakan tanpa kombinasi Ctrl.

6. Program akan menghasilkan error karena variabel model masih bernilai `null` saat `initComponents()` dipanggil. Akibatnya, `JTable` tidak dapat menggunakan model yang belum dibuat tersebut.

Refleksi:
1. Sebab, `JTable` hanya bertugas menampilkan data, sedangkan penyimpanan data dilakukan oleh `TableModel`.

2. Perubahan pada tampilan tabel tidak terjadi secara langsung karena `JTable` tidak memperoleh notifikasi bahwa data telah berubah.

3. Mnemonic dijalankan dengan menekan Alt bersama huruf tertentu, sedangkan accelerator merupakan shortcut, misalnya Ctrl+N, untuk menjalankan suatu perintah secara langsung.

4. Tujuannya agar pengguna menyelesaikan proses pengisian dialog atau membatalkannya terlebih dahulu sebelum kembali menggunakan jendela utama.

5. Data yang dihapus berpotensi keliru karena urutan baris setelah proses pencarian dapat berbeda dari posisi baris sebenarnya di dalam model.

6. Model diperlukan ketika `initComponents()` dijalankan untuk mengatur data pada `JTable`. Oleh karena itu, model harus dibuat lebih dahulu agar tidak memiliki nilai `null`.
