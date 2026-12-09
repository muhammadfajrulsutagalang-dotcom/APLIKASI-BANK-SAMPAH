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
            Tampilan.info("Anda sudah mencapai kategori tertinggi.");
        } else if (totalBerat >= Data.BATAS_PERAK) {
            Tampilan.info("Kurang " + Utilitas.formatBerat(Data.BATAS_EMAS - totalBerat) + " lagi menuju Emas.");
        } else {
            Tampilan.info("Kurang " + Utilitas.formatBerat(Data.BATAS_PERAK - totalBerat) + " lagi menuju Perak.");
        }
    }

    // MENAMPILKAN STATUS NASABAH DAN STOK PRODUK
    static void tampilStatus() {

        Tampilan.judul("KATEGORI NASABAH");
        System.out.println("Emas >= 20 kg | Perak >= 10 kg | Perunggu > 0 kg");

        int[] lebar = {5, 16, 13, 11};
        Tampilan.kepalaTabel(new String[] {"ID", "Nama", "Total Berat", "Kategori"}, lebar);

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            double total = Statistik.totalBeratNasabah(i);
            Tampilan.barisTabel(new String[] {Data.idNasabah[i], Data.namaNasabah[i],
                Utilitas.formatBerat(total), tentukanKategori(total)}, lebar);
        }

        Tampilan.tutupTabel(lebar);

        Tampilan.judul("STATUS STOK PRODUK");
        System.out.println("Habis = 0 | Menipis < 10 | Aman >= 10");

        int[] lebarStok = {20, 5, 7};
        Tampilan.kepalaTabel(new String[] {"Produk", "Stok", "Status"}, lebarStok);

        for (int i = 0; i < Data.jumlahProduk; i++) {
            Tampilan.barisTabel(new String[] {Data.namaProduk[i], String.valueOf(Data.stokProduk[i]),
                tentukanStatusStok(Data.stokProduk[i])}, lebarStok);
        }

        Tampilan.tutupTabel(lebarStok);
    }
}
