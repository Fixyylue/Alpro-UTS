# Pengelolaan stok gudang

Pengelolaan stok gudang merupakan kegiatan untuk memastikan jumlah persediaan barang tetap sesuai dengan kebutuhan. Permasalahan yang sering terjadi adalah stok barang habis, jumlah stok terlalu sedikit, atau stok terlalu banyak sehingga dapat menghambat pengelolaan gudang. Oleh karena itu, diperlukan suatu algoritma yang dapat menghitung stok akhir berdasarkan stok awal, barang masuk, dan barang keluar, kemudian menentukan kondisi stok secara otomatis. 

Algoritma ini menerima input berupa jumlah barang, kode dan nama barang, stok awal, jumlah barang masuk, jumlah barang keluar, serta batas minimum dan maksimum stok. Stok akhir dihitung menggunakan rumus stok awal + barang masuk − barang keluar. Selanjutnya, sistem menentukan status barang menjadi HABIS, KRITIS, AMAN, atau BERLEBIH menggunakan percabangan bertingkat. Karena data yang diproses dapat berjumlah banyak, digunakan perulangan FOR untuk memproses setiap barang sampai seluruh data selesai. Sistem kemudian menampilkan kondisi setiap barang dan jumlah barang yang perlu dipesan kembali

<img width="418" height="1306" alt="image" src="https://github.com/user-attachments/assets/6d88f39d-16f8-40f3-8f5b-74053c44fe81" />
