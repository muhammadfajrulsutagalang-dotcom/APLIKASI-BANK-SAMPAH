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

        Tampilan.judul("STATISTIK BANK SAMPAH");
        Tampilan.kartu(new String[] {"Jumlah Nasabah", "Jumlah Transaksi", "Total Sampah",
            "Total Nilai Setoran", "Jumlah Produk"},
                new String[] {String.valueOf(Data.jumlahNasabah), String.valueOf(Data.jumlahTransaksi),
                    Utilitas.formatBerat(totalBerat), Utilitas.formatRupiah(totalNilai),
                    String.valueOf(Data.jumlahProduk)});

        if (Data.jumlahTransaksi == 0) {
            Tampilan.info("Belum ada transaksi untuk dihitung.");
            return;
        }

        int maks = cariTransaksiTerberat();
        int min = cariTransaksiTeringan();
        int teraktif = cariNasabahTeraktif();

        Tampilan.kartu(new String[] {"Rata-rata Berat", "Rata-rata Nilai", "Setoran Terberat",
            "Setoran Teringan", "Nasabah Teraktif"},
                new String[] {Utilitas.formatBerat(totalBerat / Data.jumlahTransaksi),
                    Utilitas.formatRupiah(totalNilai / Data.jumlahTransaksi),
                    Utilitas.formatBerat(Data.beratTransaksi[maks]) + " (" + Data.jenisTransaksi[maks] + ")",
                    Utilitas.formatBerat(Data.beratTransaksi[min]) + " (" + Data.jenisTransaksi[min] + ")",
                    Data.namaNasabah[teraktif] + " (" + Utilitas.formatBerat(totalBeratNasabah(teraktif)) + ")"});

        System.out.println("\nPersentase Berat per Jenis Sampah:");

        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            double berat = totalBeratJenis(i);
            double persen = hitungPersentase(berat, totalBerat);

            System.out.println(Tampilan.rata(Data.jenisSampah[i], 16, false) + Tampilan.grafik(persen)
                    + " " + String.format(Locale.forLanguageTag("id-ID"), "%5.1f%%", persen)
                    + "  " + Utilitas.formatBerat(berat));
        }
    }
}
