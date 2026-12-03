# Pengelolaan stok gudang

Pengelolaan stok gudang merupakan kegiatan untuk memastikan jumlah persediaan barang tetap sesuai dengan kebutuhan. Permasalahan yang sering terjadi adalah stok barang habis, jumlah stok terlalu sedikit, atau stok terlalu banyak sehingga dapat menghambat pengelolaan gudang. Oleh karena itu, diperlukan suatu algoritma yang dapat menghitung stok akhir berdasarkan stok awal, barang masuk, dan barang keluar, kemudian menentukan kondisi stok secara otomatis. 

Algoritma ini menerima input berupa jumlah barang, kode dan nama barang, stok awal, jumlah barang masuk, jumlah barang keluar, serta batas minimum dan maksimum stok. Stok akhir dihitung menggunakan rumus stok awal + barang masuk − barang keluar. Selanjutnya, sistem menentukan status barang menjadi HABIS, KRITIS, AMAN, atau BERLEBIH menggunakan percabangan bertingkat. Karena data yang diproses dapat berjumlah banyak, digunakan perulangan FOR untuk memproses setiap barang sampai seluruh data selesai. Sistem kemudian menampilkan kondisi setiap barang dan jumlah barang yang perlu dipesan kembali

Algoritma Pengelolaan Stok Gudang
1. Mulai
2. Masukan jumlah barang
3. Inisialisasi variabel
   - Jumlah Habis = 0
   - Jumlah Kritis = 0
   - Jumlah Aman = 0
   - Jumlah Berlebih = 0
   - Jumlah Pesan = 0
   - i = 1
4. periksa apakah i ≤ n
5. Jika Ya, input data barang berupa kode, nama, stok awal, barang masuk, barang keluar, stok minimum, dan stok maksimum
6. Hitung stok akhir
7. Periksa kondisi stok akhir
    - Jika stok akhir ≤ 0, maka status HABIS dengan rekomendasi "Segera Pesan"
    - Jika tidak, periksa apakah stok akhir kurang dari stok minimum
    - Jika Ya, maka status KRITIS dengan rekomendasi "Segera Pesan"
    - Jika tidak, periksa apakah stok akhir ≤ stok maksimum
    - Jika Ya, maka status AMAN dengan rekomendasi "Tidak Perlu Pesan"
    - Jika tidak, maka status BERLEBIH dengan rekomendasi "Kurangi Pembelian Sementara"
8. Tampilkan hasil untuk satu barang yang meliputi kode, nama, stok akhir, status, dan rekomendasi
9. Tambahkan nilai i = i + 1
10. Kembali ke langkah 4 untuk memeriksa barang berikutnya
11. Jika i > n, tampilkan rekapitulasi semua kategori
12. Selesai

Flowchart

<img width="418" height="1306" alt="image" src="https://github.com/user-attachments/assets/6d88f39d-16f8-40f3-8f5b-74053c44fe81" />
