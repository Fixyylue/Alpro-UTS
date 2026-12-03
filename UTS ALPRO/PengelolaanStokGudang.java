import java.util.Scanner;

public class PengelolaanStokGudang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahHabis = 0, jumlahKritis = 0, jumlahAman = 0;
        int jumlahBerlebih = 0, jumlahPesan = 0;

        System.out.println("=== SISTEM PENGELOLAAN STOK GUDANG KOMPONEN ELEKTRO ===");
        System.out.print("Masukkan jumlah jenis barang: ");
        int jumlahBarang = input.nextInt();

        // Validasi jumlah barang
        while (jumlahBarang <= 0) {
            System.out.print("[Error] Jumlah barang harus > 0. Masukkan ulang: ");
            jumlahBarang = input.nextInt();
        }

        for (int i = 1; i <= jumlahBarang; i++) {
            input.nextLine(); // Membersihkan buffer newline
            System.out.println("\n--- Data Barang ke-" + i + " ---");
            System.out.print("Kode Barang   : ");
            String kodeBarang = input.nextLine();
            System.out.print("Nama Barang   : ");
            String namaBarang = input.nextLine();

            int stokAwal, barangMasuk, barangKeluar, stokMin, stokMaks;
            while (true) {
                System.out.print("Stok Awal     : "); stokAwal = input.nextInt();
                System.out.print("Barang Masuk  : "); barangMasuk = input.nextInt();
                System.out.print("Barang Keluar : "); barangKeluar = input.nextInt();
                System.out.print("Stok Minimum  : "); stokMin = input.nextInt();
                System.out.print("Stok Maksimum : "); stokMaks = input.nextInt();

                if (stokAwal < 0 || barangMasuk < 0 || barangKeluar < 0 || stokMin < 0 || stokMaks < 0) {
                    System.out.println("[Error] Nilai stok tidak boleh negatif! Ulangi input barang.");
                } else if (stokMaks < stokMin) {
                    System.out.println("[Error] Stok maksimum harus >= stok minimum! Ulangi input barang.");
                } else if (barangKeluar > (stokAwal + barangMasuk)) {
                    System.out.println("[Error] Barang keluar melebihi total stok tersedia! Ulangi input barang.");
                } else {
                    break;
                }
            }

            // Proses perhitungan stok akhir
            int stokAkhir = stokAwal + barangMasuk - barangKeluar;
            String statusStok, rekomendasi;

            // Percabangan bertingkat penentuan status stok
            if (stokAkhir <= 0) {
                statusStok = "HABIS";
                rekomendasi = "Segera lakukan pemesanan kembali";
                jumlahHabis++;
                jumlahPesan++;
            } else if (stokAkhir < stokMin) {
                statusStok = "KRITIS";
                rekomendasi = "Segera lakukan pemesanan kembali";
                jumlahKritis++;
                jumlahPesan++;
            } else if (stokAkhir <= stokMaks) {
                statusStok = "AMAN";
                rekomendasi = "Tidak perlu melakukan pemesanan";
                jumlahAman++;
            } else {
                statusStok = "BERLEBIH";
                rekomendasi = "Kurangi pembelian sementara";
                jumlahBerlebih++;
            }

            // Output hasil per barang
            System.out.println("\n>> Hasil Evaluasi Barang ke-" + i + ":");
            System.out.println("Kode Barang : " + kodeBarang);
            System.out.println("Nama Barang : " + namaBarang);
            System.out.println("Stok Akhir  : " + stokAkhir);
            System.out.println("Status Stok : " + statusStok);
            System.out.println("Rekomendasi : " + rekomendasi);
        }

        // Output rekapitulasi akhir
        System.out.println("\n=== REKAPITULASI STOK GUDANG ===");
        System.out.println("Barang Habis    : " + jumlahHabis);
        System.out.println("Barang Kritis   : " + jumlahKritis);
        System.out.println("Barang Aman     : " + jumlahAman);
        System.out.println("Barang Berlebih : " + jumlahBerlebih);
        System.out.println("Perlu Dipesan   : " + jumlahPesan);
        input.close();
    }
}
