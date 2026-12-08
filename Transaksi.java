import java.time.LocalDate;

// Harga sampah, setoran, dan laporan
public class Transaksi {

    // MENU HARGA SAMPAH
    static void menuHargaSampah() {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.judul("JENIS DAN HARGA SAMPAH");
            tampilHargaSampah();
            Tampilan.menu("PILIHAN", new String[] {"[1] Perbarui Harga Sampah", "[0] Kembali"});

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            if (pilihan == 1) {
                perbaruiHarga();
                Tampilan.jeda();
            } else if (pilihan != 0) {
                Tampilan.gagal("Pilihan tidak tersedia!");
                Tampilan.jeda();
            }

        } while (pilihan != 0);
    }

    // MENAMPILKAN HARGA SAMPAH
    static void tampilHargaSampah() {

        int[] lebar = {3, 20, 14};
        Tampilan.kepalaTabel(new String[] {"No", "Jenis Sampah", "Harga/kg"}, lebar);

        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            Tampilan.barisTabel(new String[] {String.valueOf(i + 1), Data.jenisSampah[i],
                Utilitas.formatRupiah(Data.hargaSampah[i])}, lebar);
        }

        Tampilan.tutupTabel(lebar);
    }

    // MEMPERBARUI HARGA
    static void perbaruiHarga() {

        int pilihan = Utilitas.bacaIntRentang("Pilih jenis sampah: ", 1, Data.jumlahJenisSampah);
        int hargaBaru = Utilitas.bacaIntRentang("Masukkan harga baru per kg (tanpa titik): Rp",
                1, Data.MAKS_HARGA_SAMPAH);

        Data.hargaSampah[pilihan - 1] = hargaBaru;
        FileData.simpanData();

        Tampilan.sukses("Harga sampah berhasil diperbarui!");
    }

    // TRANSAKSI SETORAN SAMPAH
    static void transaksiSetoran() {

        if (Data.jumlahTransaksi >= Data.idNasabahTransaksi.length) {
            Tampilan.gagal("Kapasitas transaksi sudah penuh!");
            return;
        }

        Tampilan.judul("TRANSAKSI SETORAN");

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah: ");

        int index = Nasabah.cariNasabah(id);

        if (index == -1) {
            Tampilan.gagal("Nasabah tidak ditemukan!");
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

        Tampilan.judul("SETORAN BERHASIL");
        Tampilan.kartu(new String[] {"Nama Nasabah", "Jenis Sampah", "Berat", "Harga/kg",
            "Total Setoran", "Saldo Baru"},
                new String[] {Data.namaNasabah[index], Data.jenisSampah[jenis],
                    Utilitas.formatBerat(berat), Utilitas.formatRupiah(Data.hargaSampah[jenis]),
                    Utilitas.formatRupiah(total), Utilitas.formatRupiah(Data.saldoNasabah[index])});

        if (!kategoriBaru.equals(kategoriLama)) {
            Tampilan.sukses("Selamat! Kategori naik: " + kategoriLama + " -> " + kategoriBaru);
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

        Tampilan.judul("LAPORAN TRANSAKSI");

        if (Data.jumlahTransaksi == 0) {
            Tampilan.info("Belum ada transaksi.");
            return;
        }

        int[] lebar = {3, 10, 5, 12, 14, 11, 14};
        Tampilan.kepalaTabel(new String[] {"No", "Tanggal", "ID", "Nama", "Jenis", "Berat", "Nilai"}, lebar);

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            int index = Nasabah.cariNasabah(Data.idNasabahTransaksi[i]);
            String nama = index != -1 ? Data.namaNasabah[index] : "-";

            Tampilan.barisTabel(new String[] {String.valueOf(i + 1), Data.tanggalTransaksi[i],
                Data.idNasabahTransaksi[i], nama, Data.jenisTransaksi[i],
                Utilitas.formatBerat(Data.beratTransaksi[i]),
                Utilitas.formatRupiah(Data.nilaiTransaksi[i])}, lebar);
        }

        Tampilan.tutupTabel(lebar);
        Tampilan.kartu(new String[] {"Total Transaksi", "Total Berat", "Total Nilai"},
                new String[] {String.valueOf(Data.jumlahTransaksi),
                    Utilitas.formatBerat(Statistik.hitungTotalBerat()),
                    Utilitas.formatRupiah(Statistik.hitungTotalNilai())});
    }
}
