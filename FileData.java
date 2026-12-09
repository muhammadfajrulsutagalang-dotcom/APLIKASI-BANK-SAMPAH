import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

// Menyimpan dan memuat data dari file Excel (data.xlsx)
public class FileData {

    // NAMA FILE PENYIMPANAN DATA
    static final String FILE_DATA = "data.xlsx";

    // MENYIMPAN SEMUA DATA KE FILE EXCEL (satu sheet per jenis data)
    static void simpanData() {

        String[][] nasabah = new String[Data.jumlahNasabah + 1][];
        nasabah[0] = new String[] {"ID", "Nama", "Telepon", "Alamat", "Saldo"};
        for (int i = 0; i < Data.jumlahNasabah; i++) {
            nasabah[i + 1] = new String[] {Data.idNasabah[i], Data.namaNasabah[i],
                Data.teleponNasabah[i], Data.alamatNasabah[i], String.valueOf(Data.saldoNasabah[i])};
        }

        String[][] harga = new String[Data.jumlahJenisSampah + 1][];
        harga[0] = new String[] {"Jenis Sampah", "Harga per kg"};
        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            harga[i + 1] = new String[] {Data.jenisSampah[i], String.valueOf(Data.hargaSampah[i])};
        }

        String[][] transaksi = new String[Data.jumlahTransaksi + 1][];
        transaksi[0] = new String[] {"ID Nasabah", "Jenis Sampah", "Berat (kg)", "Nilai", "Tanggal"};
        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            transaksi[i + 1] = new String[] {Data.idNasabahTransaksi[i], Data.jenisTransaksi[i],
                String.valueOf(Data.beratTransaksi[i]), String.valueOf(Data.nilaiTransaksi[i]),
                Data.tanggalTransaksi[i]};
        }

        String[][] produk = new String[Data.jumlahProduk + 1][];
        produk[0] = new String[] {"Nama Produk", "Bahan", "Harga", "Stok"};
        for (int i = 0; i < Data.jumlahProduk; i++) {
            produk[i + 1] = new String[] {Data.namaProduk[i], Data.bahanProduk[i],
                String.valueOf(Data.hargaProduk[i]), String.valueOf(Data.stokProduk[i])};
        }

        try {
            Xlsx.tulis(FILE_DATA,
                    new String[] {"Nasabah", "Harga Sampah", "Transaksi", "Produk"},
                    new String[][][] {nasabah, harga, transaksi, produk},
                    new boolean[][] {
                        {false, false, false, false, true},
                        {false, true},
                        {false, false, true, true, false},
                        {false, false, true, true}});
        } catch (IOException e) {
            Tampilan.gagal("Data gagal disimpan! Jika " + FILE_DATA
                    + " sedang dibuka di Excel, tutup dulu. (" + e.getMessage() + ")");
        }
    }

    // MEMUAT SEMUA DATA DARI FILE EXCEL KE ARRAY
    static void muatData() throws Exception {

        ZipFile zip = new ZipFile(FILE_DATA);

        try {
            String[] teksBersama = Xlsx.bacaTeksBersama(zip);

            String[][] nasabah = Xlsx.bacaSheet(zip, 1, 5, teksBersama);
            Data.jumlahNasabah = 0;
            for (int i = 1; i < nasabah.length; i++) {
                if (nasabah[i][0].isEmpty()) {
                    continue;
                }
                Data.idNasabah[Data.jumlahNasabah] = nasabah[i][0];
                Data.namaNasabah[Data.jumlahNasabah] = nasabah[i][1];
                Data.teleponNasabah[Data.jumlahNasabah] = nasabah[i][2];
                Data.alamatNasabah[Data.jumlahNasabah] = nasabah[i][3];
                Data.saldoNasabah[Data.jumlahNasabah] = Double.parseDouble(nasabah[i][4]);
                Data.jumlahNasabah++;
            }

            String[][] harga = Xlsx.bacaSheet(zip, 2, 2, teksBersama);
            for (int i = 0; i < Data.jumlahJenisSampah; i++) {
                Data.hargaSampah[i] = Double.parseDouble(harga[i + 1][1]);
            }

            String[][] transaksi = Xlsx.bacaSheet(zip, 3, 5, teksBersama);
            Data.jumlahTransaksi = 0;
            for (int i = 1; i < transaksi.length; i++) {
                if (transaksi[i][0].isEmpty()) {
                    continue;
                }
                if (Nasabah.cariNasabah(transaksi[i][0]) == -1) {
                    throw new IOException("Transaksi milik ID tidak dikenal: " + transaksi[i][0]);
                }
                Data.idNasabahTransaksi[Data.jumlahTransaksi] = transaksi[i][0];
                Data.jenisTransaksi[Data.jumlahTransaksi] = transaksi[i][1];
                Data.beratTransaksi[Data.jumlahTransaksi] = Double.parseDouble(transaksi[i][2]);
                Data.nilaiTransaksi[Data.jumlahTransaksi] = Double.parseDouble(transaksi[i][3]);
                Data.tanggalTransaksi[Data.jumlahTransaksi] = transaksi[i][4];
                Data.jumlahTransaksi++;
            }

            String[][] produk = Xlsx.bacaSheet(zip, 4, 4, teksBersama);
            Data.jumlahProduk = 0;
            for (int i = 1; i < produk.length; i++) {
                if (produk[i][0].isEmpty()) {
                    continue;
                }
                Data.namaProduk[Data.jumlahProduk] = produk[i][0];
                Data.bahanProduk[Data.jumlahProduk] = produk[i][1];
                Data.hargaProduk[Data.jumlahProduk] = Double.parseDouble(produk[i][2]);
                Data.stokProduk[Data.jumlahProduk] = (int) Double.parseDouble(produk[i][3]);
                Data.jumlahProduk++;
            }
        } finally {
            zip.close();
        }
    }

    // MENYIAPKAN DATA SAAT PROGRAM DIMULAI
    static boolean siapkanData() {

        // Pertama kali dijalankan: pakai data contoh lalu buat file Excel
        if (!new File(FILE_DATA).exists()) {
            Data.isiDataAwal();
            simpanData();
            return true;
        }

        try {
            muatData();
            return true;
        } catch (Exception e) {
            Tampilan.gagal("File " + FILE_DATA + " rusak atau isinya tidak sesuai: " + e.getMessage());
            System.out.println("Perbaiki isinya di Excel, atau hapus file itu untuk kembali ke data contoh.");
            return false;
        }
    }
}
