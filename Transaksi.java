import java.time.LocalDate;

// Harga sampah, setoran, dan laporan
public class Transaksi {

    // MENU HARGA SAMPAH
    static void menuHargaSampah() {

        int pilihan;

        do {
            System.out.println("\n======= JENIS DAN HARGA SAMPAH =======");
            tampilHargaSampah();

            System.out.println("\n1. Perbarui Harga Sampah");
            System.out.println("0. Kembali");

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            if (pilihan == 1) {
                perbaruiHarga();
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // MENAMPILKAN HARGA SAMPAH
    static void tampilHargaSampah() {

        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            System.out.println((i + 1) + ". " + Data.jenisSampah[i]
                    + " - " + Utilitas.formatRupiah(Data.hargaSampah[i]) + "/kg");
        }
    }

    // MEMPERBARUI HARGA
    static void perbaruiHarga() {

        tampilHargaSampah();

        int pilihan = Utilitas.bacaIntRentang("Pilih jenis sampah: ", 1, Data.jumlahJenisSampah);
        int hargaBaru = Utilitas.bacaIntRentang("Masukkan harga baru per kg (tanpa titik): Rp",
                1, Data.MAKS_HARGA_SAMPAH);

        Data.hargaSampah[pilihan - 1] = hargaBaru;
        FileData.simpanData();

        System.out.println("Harga sampah berhasil diperbarui!");
    }

    // TRANSAKSI SETORAN SAMPAH
    static void transaksiSetoran() {

        if (Data.jumlahTransaksi >= Data.idNasabahTransaksi.length) {
            System.out.println("Kapasitas transaksi sudah penuh!");
            return;
        }

        System.out.println("\n========== TRANSAKSI SETORAN ==========");

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah: ");

        int index = Nasabah.cariNasabah(id);

        if (index == -1) {
            System.out.println("Nasabah tidak ditemukan!");
            return;
        }

        System.out.println("Nama Nasabah: " + Data.namaNasabah[index]);

        tampilHargaSampah();

        int jenis = Utilitas.bacaIntRentang("Pilih jenis sampah: ", 1, Data.jumlahJenisSampah) - 1;
        double berat = Utilitas.bacaBerat("Masukkan berat sampah (kg, contoh 2,5): ");

        String kategoriLama = Kategori.tentukanKategori(Statistik.totalBeratNasabah(index));

        simpanTransaksi(index, jenis, berat, LocalDate.now().toString());
        FileData.simpanData();

        double total = Data.nilaiTransaksi[Data.jumlahTransaksi - 1];
        String kategoriBaru = Kategori.tentukanKategori(Statistik.totalBeratNasabah(index));

        System.out.println("\n========== SETORAN BERHASIL ==========");
        System.out.println("Nama Nasabah : " + Data.namaNasabah[index]);
        System.out.println("Jenis Sampah : " + Data.jenisSampah[jenis]);
        System.out.println("Berat        : " + Utilitas.formatBerat(berat));
        System.out.println("Harga/kg     : " + Utilitas.formatRupiah(Data.hargaSampah[jenis]));
        System.out.println("Total Setoran: " + Utilitas.formatRupiah(total));
        System.out.println("Saldo Baru   : " + Utilitas.formatRupiah(Data.saldoNasabah[index]));

        if (!kategoriBaru.equals(kategoriLama)) {
            System.out.println("Selamat! Kategori naik: " + kategoriLama + " -> " + kategoriBaru);
        }
    }

    // MENYIMPAN TRANSAKSI DAN MENAMBAH SALDO NASABAH
    static void simpanTransaksi(int index, int jenis, double berat, String tanggal) {

        double total = hitungNilaiSetoran(berat, Data.hargaSampah[jenis]);

        Data.saldoNasabah[index] += total;

        Data.idNasabahTransaksi[Data.jumlahTransaksi] = Data.idNasabah[index];
        Data.jenisTransaksi[Data.jumlahTransaksi] = Data.jenisSampah[jenis];
        Data.beratTransaksi[Data.jumlahTransaksi] = berat;
        Data.nilaiTransaksi[Data.jumlahTransaksi] = total;
        Data.tanggalTransaksi[Data.jumlahTransaksi] = tanggal;

        Data.jumlahTransaksi++;
    }

    // MENGHITUNG NILAI SETORAN
    static double hitungNilaiSetoran(double berat, double harga) {
        return berat * harga;
    }

    // LAPORAN TRANSAKSI
    static void laporanTransaksi() {

        System.out.println("\n========== LAPORAN TRANSAKSI ==========");

        if (Data.jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalBerat = 0;
        double totalNilai = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {

            int index = Nasabah.cariNasabah(Data.idNasabahTransaksi[i]);

            System.out.println("----------------------------------");
            System.out.println("Transaksi ke : " + (i + 1));
            System.out.println("ID Nasabah   : " + Data.idNasabahTransaksi[i]);

            if (index != -1) {
                System.out.println("Nama         : " + Data.namaNasabah[index]);
            }

            System.out.println("Tanggal      : " + Data.tanggalTransaksi[i]);
            System.out.println("Jenis Sampah : " + Data.jenisTransaksi[i]);
            System.out.println("Berat        : " + Utilitas.formatBerat(Data.beratTransaksi[i]));
            System.out.println("Nilai        : " + Utilitas.formatRupiah(Data.nilaiTransaksi[i]));

            totalBerat += Data.beratTransaksi[i];
            totalNilai += Data.nilaiTransaksi[i];
        }

        System.out.println("----------------------------------");
        System.out.println("Total Transaksi : " + Data.jumlahTransaksi);
        System.out.println("Total Berat     : " + Utilitas.formatBerat(totalBerat));
        System.out.println("Total Nilai     : " + Utilitas.formatRupiah(totalNilai));
    }
}
