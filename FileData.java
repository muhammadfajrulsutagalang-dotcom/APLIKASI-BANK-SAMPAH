import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

// Menyimpan dan memuat data dari file teks
public class FileData {

    // NAMA FILE PENYIMPANAN DATA
    static final String FILE_NASABAH = "nasabah.txt";
    static final String FILE_HARGA = "harga.txt";
    static final String FILE_TRANSAKSI = "transaksi.txt";
    static final String FILE_PRODUK = "produk.txt";

    // MENYIMPAN SEMUA DATA KE FILE (kolom dipisahkan tanda |)
    static void simpanData() {
        try {
            PrintWriter file = new PrintWriter(FILE_NASABAH, "UTF-8");
            for (int i = 0; i < Data.jumlahNasabah; i++) {
                file.println(Data.idNasabah[i] + "|" + Data.namaNasabah[i] + "|" + Data.teleponNasabah[i]
                        + "|" + Data.alamatNasabah[i] + "|" + Data.saldoNasabah[i]);
            }
            file.close();

            file = new PrintWriter(FILE_HARGA, "UTF-8");
            for (int i = 0; i < Data.jumlahJenisSampah; i++) {
                file.println(Data.hargaSampah[i]);
            }
            file.close();

            file = new PrintWriter(FILE_TRANSAKSI, "UTF-8");
            for (int i = 0; i < Data.jumlahTransaksi; i++) {
                file.println(Data.idNasabahTransaksi[i] + "|" + Data.jenisTransaksi[i] + "|"
                        + Data.beratTransaksi[i] + "|" + Data.nilaiTransaksi[i] + "|" + Data.tanggalTransaksi[i]);
            }
            file.close();

            file = new PrintWriter(FILE_PRODUK, "UTF-8");
            for (int i = 0; i < Data.jumlahProduk; i++) {
                file.println(Data.namaProduk[i] + "|" + Data.bahanProduk[i] + "|"
                        + Data.hargaProduk[i] + "|" + Data.stokProduk[i]);
            }
            file.close();
        } catch (IOException e) {
            System.out.println("Peringatan: data gagal disimpan! " + e.getMessage());
        }
    }

    // MEMUAT SEMUA DATA DARI FILE KE ARRAY
    static void muatData() throws IOException {

        Scanner file = new Scanner(new File(FILE_NASABAH), "UTF-8");
        Data.jumlahNasabah = 0;
        while (file.hasNextLine()) {
            String[] kolom = file.nextLine().split("\\|");
            Data.idNasabah[Data.jumlahNasabah] = kolom[0];
            Data.namaNasabah[Data.jumlahNasabah] = kolom[1];
            Data.teleponNasabah[Data.jumlahNasabah] = kolom[2];
            Data.alamatNasabah[Data.jumlahNasabah] = kolom[3];
            Data.saldoNasabah[Data.jumlahNasabah] = Double.parseDouble(kolom[4]);
            Data.jumlahNasabah++;
        }
        file.close();

        file = new Scanner(new File(FILE_HARGA), "UTF-8");
        for (int i = 0; i < Data.jumlahJenisSampah; i++) {
            Data.hargaSampah[i] = Double.parseDouble(file.nextLine());
        }
        file.close();

        file = new Scanner(new File(FILE_TRANSAKSI), "UTF-8");
        Data.jumlahTransaksi = 0;
        while (file.hasNextLine()) {
            String[] kolom = file.nextLine().split("\\|");

            if (Nasabah.cariNasabah(kolom[0]) == -1) {
                throw new IOException("Transaksi milik ID tidak dikenal: " + kolom[0]);
            }

            Data.idNasabahTransaksi[Data.jumlahTransaksi] = kolom[0];
            Data.jenisTransaksi[Data.jumlahTransaksi] = kolom[1];
            Data.beratTransaksi[Data.jumlahTransaksi] = Double.parseDouble(kolom[2]);
            Data.nilaiTransaksi[Data.jumlahTransaksi] = Double.parseDouble(kolom[3]);
            Data.tanggalTransaksi[Data.jumlahTransaksi] = kolom[4];
            Data.jumlahTransaksi++;
        }
        file.close();

        file = new Scanner(new File(FILE_PRODUK), "UTF-8");
        Data.jumlahProduk = 0;
        while (file.hasNextLine()) {
            String[] kolom = file.nextLine().split("\\|");
            Data.namaProduk[Data.jumlahProduk] = kolom[0];
            Data.bahanProduk[Data.jumlahProduk] = kolom[1];
            Data.hargaProduk[Data.jumlahProduk] = Double.parseDouble(kolom[2]);
            Data.stokProduk[Data.jumlahProduk] = Integer.parseInt(kolom[3]);
            Data.jumlahProduk++;
        }
        file.close();
    }

    // MENYIAPKAN DATA SAAT PROGRAM DIMULAI
    static boolean siapkanData() {

        // Pertama kali dijalankan: pakai data contoh lalu buat file
        if (!new File(FILE_NASABAH).exists() && !new File(FILE_HARGA).exists()
                && !new File(FILE_TRANSAKSI).exists() && !new File(FILE_PRODUK).exists()) {
            Data.isiDataAwal();
            simpanData();
            return true;
        }

        try {
            muatData();
            return true;
        } catch (IOException | RuntimeException e) {
            System.out.println("File data rusak atau tidak lengkap: " + e.getMessage());
            System.out.println("Perbaiki file .txt, atau hapus keempatnya untuk kembali ke data contoh.");
            return false;
        }
    }
}
