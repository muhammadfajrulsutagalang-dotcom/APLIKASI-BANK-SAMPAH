// Klasifikasi nasabah dan status stok
public class Kategori {

    // KLASIFIKASI NASABAH BERDASARKAN TOTAL BERAT
    static String tentukanKategori(double totalBerat) {
        if (totalBerat >= Data.BATAS_EMAS) {
            return "Emas";
        } else if (totalBerat >= Data.BATAS_PERAK) {
            return "Perak";
        } else if (totalBerat > 0) {
            return "Perunggu";
        } else {
            return "Belum Aktif";
        }
    }

    // KLASIFIKASI STOK PRODUK
    static String tentukanStatusStok(int stok) {
        if (stok == 0) {
            return "Habis";
        } else if (stok < 10) {
            return "Menipis";
        } else {
            return "Aman";
        }
    }

    // INFORMASI TARGET KATEGORI BERIKUTNYA
    static void tampilTargetKategori(double totalBerat) {
        if (totalBerat >= Data.BATAS_EMAS) {
            System.out.println("Anda sudah mencapai kategori tertinggi.");
        } else if (totalBerat >= Data.BATAS_PERAK) {
            System.out.println("Kurang " + Utilitas.formatBerat(Data.BATAS_EMAS - totalBerat) + " lagi menuju Emas.");
        } else {
            System.out.println("Kurang " + Utilitas.formatBerat(Data.BATAS_PERAK - totalBerat) + " lagi menuju Perak.");
        }
    }

    // MENAMPILKAN STATUS NASABAH DAN STOK PRODUK
    static void tampilStatus() {

        System.out.println("\n========== KATEGORI NASABAH ==========");
        System.out.println("Emas >= 20 kg | Perak >= 10 kg | Perunggu > 0 kg");

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            double total = Statistik.totalBeratNasabah(i);
            System.out.println(Data.idNasabah[i] + " - " + Data.namaNasabah[i]
                    + " - " + Utilitas.formatBerat(total) + " - " + tentukanKategori(total));
        }

        System.out.println("\n========== STATUS STOK PRODUK ==========");
        System.out.println("Habis = 0 | Menipis < 10 | Aman >= 10");

        for (int i = 0; i < Data.jumlahProduk; i++) {
            System.out.println(Data.namaProduk[i] + " - stok " + Data.stokProduk[i]
                    + " - " + tentukanStatusStok(Data.stokProduk[i]));
        }
    }
}
