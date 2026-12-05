import java.util.Locale;

// Perhitungan total, rata-rata, maksimum, minimum, persentase
public class Statistik {

    // MENGHITUNG TOTAL BERAT SETORAN SEORANG NASABAH
    static double totalBeratNasabah(int index) {

        double total = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            if (Data.idNasabahTransaksi[i].equalsIgnoreCase(Data.idNasabah[index])) {
                total += Data.beratTransaksi[i];
            }
        }

        return total;
    }

    // MENGHITUNG TOTAL BERAT SEMUA TRANSAKSI
    static double hitungTotalBerat() {
        double total = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            total += Data.beratTransaksi[i];
        }

        return total;
    }

    // MENGHITUNG TOTAL NILAI SEMUA TRANSAKSI
    static double hitungTotalNilai() {
        double total = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            total += Data.nilaiTransaksi[i];
        }

        return total;
    }

    // MENGHITUNG TOTAL BERAT PER JENIS SAMPAH
    static double totalBeratJenis(int jenis) {
        double total = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            if (Data.jenisTransaksi[i].equals(Data.jenisSampah[jenis])) {
                total += Data.beratTransaksi[i];
            }
        }

        return total;
    }

    // MENGHITUNG PERSENTASE
    static double hitungPersentase(double bagian, double total) {
        if (total == 0) {
            return 0;
        }

        return bagian / total * 100;
    }

    // MENCARI INDEKS TRANSAKSI TERBERAT
    static int cariTransaksiTerberat() {
        int indeksMaks = 0;

        for (int i = 1; i < Data.jumlahTransaksi; i++) {
            if (Data.beratTransaksi[i] > Data.beratTransaksi[indeksMaks]) {
                indeksMaks = i;
            }
        }

        return indeksMaks;
    }

    // MENCARI INDEKS TRANSAKSI TERINGAN
    static int cariTransaksiTeringan() {
        int indeksMin = 0;

        for (int i = 1; i < Data.jumlahTransaksi; i++) {
            if (Data.beratTransaksi[i] < Data.beratTransaksi[indeksMin]) {
                indeksMin = i;
            }
        }

        return indeksMin;
    }

    // MENCARI NASABAH DENGAN SETORAN TERBANYAK
    static int cariNasabahTeraktif() {
        int indeksMaks = 0;

        for (int i = 1; i < Data.jumlahNasabah; i++) {
            if (totalBeratNasabah(i) > totalBeratNasabah(indeksMaks)) {
                indeksMaks = i;
            }
        }

        return indeksMaks;
    }

    // STATISTIK BANK SAMPAH
    static void statistik() {

        double totalBerat = hitungTotalBerat();
        double totalNilai = hitungTotalNilai();

        System.out.println("\n========== STATISTIK BANK SAMPAH ==========");
        System.out.println("Jumlah Nasabah     : " + Data.jumlahNasabah);
        System.out.println("Jumlah Transaksi   : " + Data.jumlahTransaksi);
        System.out.println("Total Sampah       : " + Utilitas.formatBerat(totalBerat));
        System.out.println("Total Nilai Setoran: " + Utilitas.formatRupiah(totalNilai));
        System.out.println("Jumlah Produk      : " + Data.jumlahProduk);

        if (Data.jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi untuk dihitung.");
            return;
        }

        int maks = cariTransaksiTerberat();
        int min = cariTransaksiTeringan();
        int teraktif = cariNasabahTeraktif();

        System.out.println("Rata-rata Berat    : " + Utilitas.formatBerat(totalBerat / Data.jumlahTransaksi));
        System.out.println("Rata-rata Nilai    : " + Utilitas.formatRupiah(totalNilai / Data.jumlahTransaksi));
        System.out.println("Setoran Terberat   : " + Utilitas.formatBerat(Data.beratTransaksi[maks])
                + " (" + Data.jenisTransaksi[maks] + ")");
        System.out.println("Setoran Teringan   : " + Utilitas.formatBerat(Data.beratTransaksi[min])
                + " (" + Data.jenisTransaksi[min] + ")");
        System.out.println("Nasabah Teraktif   : " + Data.namaNasabah[teraktif]
                + " (" + Utilitas.formatBerat(totalBeratNasabah(teraktif)) + ")");

        System.out.println("\nPersentase Berat per Jenis Sampah:");

        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            double berat = totalBeratJenis(i);
            System.out.println("- " + Data.jenisSampah[i] + " : " + Utilitas.formatBerat(berat) + " ("
                    + String.format(Locale.forLanguageTag("id-ID"), "%.1f",
                            hitungPersentase(berat, totalBerat)) + "%)");
        }
    }
}
