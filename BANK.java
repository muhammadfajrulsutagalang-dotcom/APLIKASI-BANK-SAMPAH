
import java.util.Scanner;
import java.time.LocalDate;

public class BANK {

    static Scanner input = new Scanner(System.in);

    // DATA NASABAH
    static String[] idNasabah = new String[100];
    static String[] namaNasabah = new String[100];
    static String[] teleponNasabah = new String[100];
    static String[] alamatNasabah = new String[100];
    static double[] saldoNasabah = new double[100];
    static int jumlahNasabah = 5;

    // DATA JENIS SAMPAH
    static String[] jenisSampah = {
        "Plastik", "Kertas", "Kardus", "Kemasan Sachet"
    };

    static double[] hargaSampah = {
        3000, 2000, 1500, 1000
    };

    static int jumlahJenisSampah = 4;

    // DATA TRANSAKSI
    static String[] idTransaksi = new String[500];
    static String[] jenisTransaksi = new String[500];
    static double[] beratTransaksi = new double[500];
    static double[] nilaiTransaksi = new double[500];
    static String[] tanggalTransaksi = new String[500];
    static int jumlahTransaksi = 0;

    // DATA KATALOG PRODUK
    static String[] namaProduk = new String[100];
    static String[] bahanProduk = new String[100];
    static double[] hargaProduk = new double[100];
    static int[] stokProduk = new int[100];
    static int jumlahProduk = 3;

    // DATA AWAL NASABAH
    static void isiDataAwal() {

        idNasabah[0] = "NS001";
        namaNasabah[0] = "Andi";
        teleponNasabah[0] = "081234567890";
        alamatNasabah[0] = "Yogyakarta";
        saldoNasabah[0] = 0;

        idNasabah[1] = "NS002";
        namaNasabah[1] = "Budi";
        teleponNasabah[1] = "081234567891";
        alamatNasabah[1] = "Sleman";
        saldoNasabah[1] = 0;

        idNasabah[2] = "NS003";
        namaNasabah[2] = "Citra";
        teleponNasabah[2] = "081234567892";
        alamatNasabah[2] = "Bantul";
        saldoNasabah[2] = 0;

        idNasabah[3] = "NS004";
        namaNasabah[3] = "Dina";
        teleponNasabah[3] = "081234567893";
        alamatNasabah[3] = "Kulon Progo";
        saldoNasabah[3] = 0;

        idNasabah[4] = "NS005";
        namaNasabah[4] = "Eko";
        teleponNasabah[4] = "081234567894";
        alamatNasabah[4] = "Gunungkidul";
        saldoNasabah[4] = 0;

        // DATA AWAL PRODUK
        namaProduk[0] = "Pot Bunga";
        bahanProduk[0] = "Plastik Daur Ulang";
        hargaProduk[0] = 15000;
        stokProduk[0] = 10;

        namaProduk[1] = "Tas Daur Ulang";
        bahanProduk[1] = "Kemasan Sachet";
        hargaProduk[1] = 25000;
        stokProduk[1] = 8;

        namaProduk[2] = "Tempat Pensil";
        bahanProduk[2] = "Kardus";
        hargaProduk[2] = 10000;
        stokProduk[2] = 15;
    }

    // MEMBACA INPUT ANGKA BULAT
    static int bacaInt(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                int angka = Integer.parseInt(input.nextLine());
                return angka;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat!");
            }
        }
    }

    // MEMBACA INPUT ANGKA DESIMAL
    static double bacaDouble(String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                double angka = Double.parseDouble(
                    input.nextLine().replace(",", ".")
                );

                if (Double.isNaN(angka) || Double.isInfinite(angka)) {
                    System.out.println("Masukkan angka yang valid!");
                    continue;
                }

                return angka;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    // MENCARI NASABAH BERDASARKAN ID
    static int cariNasabah(String id) {
        for (int i = 0; i < jumlahNasabah; i++) {
            if (idNasabah[i].equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    // MENU UTAMA
    static void menuUtama() {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("          BANK SAMPAH");
            System.out.println("==================================");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Nasabah");
            System.out.println("0. Keluar");
            System.out.println("==================================");

            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    loginAdmin();
                    break;

                case 2:
                    loginNasabah();
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan Bank Sampah.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // LOGIN ADMIN
    static void loginAdmin() {

        System.out.println("\n========== LOGIN ADMIN ==========");
        System.out.print("Masukkan ID Admin: ");
        String id = input.nextLine();

        if (id.equalsIgnoreCase("ADM001")) {
            System.out.println("Login berhasil. Selamat datang Admin!");
            menuAdmin();
        } else {
            System.out.println("ID Admin tidak ditemukan!");
        }
    }

    // LOGIN NASABAH
    static void loginNasabah() {

        System.out.println("\n========= LOGIN NASABAH =========");
        System.out.print("Masukkan ID Nasabah: ");
        String id = input.nextLine();

        int index = cariNasabah(id);

        if (index != -1) {
            System.out.println("Login berhasil. Selamat datang "
                    + namaNasabah[index] + "!");
            menuNasabah(index);
        } else {
            System.out.println("ID Nasabah tidak ditemukan!");
        }
    }

    // MENU ADMIN
    static void menuAdmin() {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("            MENU ADMIN");
            System.out.println("==================================");
            System.out.println("1. Data Nasabah");
            System.out.println("2. Jenis dan Harga Sampah");
            System.out.println("3. Transaksi Setoran");
            System.out.println("4. Katalog Produk");
            System.out.println("5. Laporan Transaksi");
            System.out.println("6. Statistik");
            System.out.println("7. Keluar");
            System.out.println("==================================");

            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    menuDataNasabah();
                    break;

                case 2:
                    menuHargaSampah();
                    break;

                case 3:
                    transaksiSetoran();
                    break;

                case 4:
                    menuKatalogAdmin();
                    break;

                case 5:
                    laporanTransaksi();
                    break;

                case 6:
                    statistik();
                    break;

                case 7:
                    System.out.println("Kembali ke menu utama.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 7);
    }

    // MENU DATA NASABAH
    static void menuDataNasabah() {

        int pilihan;

        do {
            System.out.println("\n========== DATA NASABAH ==========");
            System.out.println("1. Tambah Nasabah");
            System.out.println("2. Lihat Data Nasabah");
            System.out.println("3. Cari Nasabah");
            System.out.println("0. Kembali");

            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahNasabah();
                    break;

                case 2:
                    tampilNasabah();
                    break;

                case 3:
                    cariDataNasabah();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // MENAMBAH NASABAH
    static void tambahNasabah() {

        if (jumlahNasabah >= idNasabah.length) {
            System.out.println("Kapasitas nasabah sudah penuh!");
            return;
        }

        System.out.println("\n========== TAMBAH NASABAH ==========");

        System.out.print("Masukkan ID Nasabah: ");
        String id = input.nextLine();

        if (id.trim().isEmpty() || cariNasabah(id) != -1) {
            System.out.println("ID kosong atau sudah digunakan!");
            return;
        }

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }

        System.out.print("Masukkan Nomor Telepon: ");
        String telepon = input.nextLine();

        if (telepon.trim().isEmpty()) {
            System.out.println("Nomor telepon tidak boleh kosong!");
            return;
        }

        System.out.print("Masukkan Alamat: ");
        String alamat = input.nextLine();

        if (alamat.trim().isEmpty()) {
            System.out.println("Alamat tidak boleh kosong!");
            return;
        }

        idNasabah[jumlahNasabah] = id;
        namaNasabah[jumlahNasabah] = nama;
        teleponNasabah[jumlahNasabah] = telepon;
        alamatNasabah[jumlahNasabah] = alamat;
        saldoNasabah[jumlahNasabah] = 0;

        jumlahNasabah++;

        System.out.println("Nasabah berhasil ditambahkan!");
    }

    // MENAMPILKAN DATA NASABAH
    static void tampilNasabah() {

        System.out.println("\n========== DAFTAR NASABAH ==========");

        if (jumlahNasabah == 0) {
            System.out.println("Belum ada data nasabah.");
            return;
        }

        for (int i = 0; i < jumlahNasabah; i++) {
            System.out.println("----------------------------------");
            System.out.println("ID       : " + idNasabah[i]);
            System.out.println("Nama     : " + namaNasabah[i]);
            System.out.println("Telepon  : " + teleponNasabah[i]);
            System.out.println("Alamat   : " + alamatNasabah[i]);
            System.out.println("Saldo    : Rp" + String.format("%,.0f", saldoNasabah[i]));
        }
    }

    // MENCARI DATA NASABAH
    static void cariDataNasabah() {

        System.out.print("Masukkan ID Nasabah: ");
        String id = input.nextLine();

        int index = cariNasabah(id);

        if (index != -1) {
            System.out.println("\nData nasabah ditemukan!");
            System.out.println("ID      : " + idNasabah[index]);
            System.out.println("Nama    : " + namaNasabah[index]);
            System.out.println("Telepon : " + teleponNasabah[index]);
            System.out.println("Alamat  : " + alamatNasabah[index]);
            System.out.println("Saldo   : Rp" + String.format("%,.0f", saldoNasabah[index]));
        } else {
            System.out.println("Nasabah tidak ditemukan!");
        }
    }

    // MENU HARGA SAMPAH
    static void menuHargaSampah() {

        int pilihan;

        do {
            System.out.println("\n======= JENIS DAN HARGA SAMPAH =======");
            tampilHargaSampah();

            System.out.println("\n1. Perbarui Harga Sampah");
            System.out.println("0. Kembali");

            pilihan = bacaInt("Pilih menu: ");

            if (pilihan == 1) {
                perbaruiHarga();
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // MENAMPILKAN HARGA SAMPAH
    static void tampilHargaSampah() {

        for (int i = 0; i < jumlahJenisSampah; i++) {
            System.out.println((i + 1) + ". " + jenisSampah[i]
                    + " - Rp" + String.format("%,.0f", hargaSampah[i]) + "/kg");
        }
    }

    // MEMPERBARUI HARGA
    static void perbaruiHarga() {

        tampilHargaSampah();

        int pilihan = bacaInt("Pilih jenis sampah: ");

        if (pilihan < 1 || pilihan > jumlahJenisSampah) {
            System.out.println("Jenis sampah tidak tersedia!");
            return;
        }

        double hargaBaru = bacaDouble("Masukkan harga baru per kg: ");

        if (hargaBaru <= 0) {
            System.out.println("Harga harus lebih dari nol!");
            return;
        }

        hargaSampah[pilihan - 1] = hargaBaru;

        System.out.println("Harga sampah berhasil diperbarui!");
    }

    // TRANSAKSI SETORAN SAMPAH
    static void transaksiSetoran() {

        if (jumlahTransaksi >= idTransaksi.length) {
            System.out.println("Kapasitas transaksi sudah penuh!");
            return;
        }

        System.out.println("\n========== TRANSAKSI SETORAN ==========");

        System.out.print("Masukkan ID Nasabah: ");
        String id = input.nextLine();

        int index = cariNasabah(id);

        if (index == -1) {
            System.out.println("Nasabah tidak ditemukan!");
            return;
        }

        System.out.println("Nama Nasabah: " + namaNasabah[index]);

        tampilHargaSampah();

        int pilihan = bacaInt("Pilih jenis sampah: ");

        if (pilihan < 1 || pilihan > jumlahJenisSampah) {
            System.out.println("Jenis sampah tidak tersedia!");
            return;
        }

        double berat = bacaDouble("Masukkan berat sampah (kg): ");

        if (berat <= 0) {
            System.out.println("Berat harus lebih dari nol!");
            return;
        }

        int jenis = pilihan - 1;

        double total = hitungNilaiSetoran(berat, hargaSampah[jenis]);

        // MENAMBAHKAN SALDO NASABAH
        saldoNasabah[index] += total;

        // MENYIMPAN TRANSAKSI
        idTransaksi[jumlahTransaksi] = idNasabah[index];
        jenisTransaksi[jumlahTransaksi] = jenisSampah[jenis];
        beratTransaksi[jumlahTransaksi] = berat;
        nilaiTransaksi[jumlahTransaksi] = total;
        tanggalTransaksi[jumlahTransaksi] = LocalDate.now().toString();

        jumlahTransaksi++;

        System.out.println("\n========== SETORAN BERHASIL ==========");
        System.out.println("Nama Nasabah : " + namaNasabah[index]);
        System.out.println("Jenis Sampah : " + jenisSampah[jenis]);
        System.out.println("Berat        : " + berat + " kg");
        System.out.println("Harga/kg     : Rp" + String.format("%,.0f", hargaSampah[jenis]));
        System.out.println("Total Setoran: Rp" + String.format("%,.0f", total));
        System.out.println("Saldo Baru   : Rp" + String.format("%,.0f", saldoNasabah[index]));
    }

    // MENGHITUNG NILAI SETORAN
    static double hitungNilaiSetoran(double berat, double harga) {
        return berat * harga;
    }

    // MENU KATALOG ADMIN
    static void menuKatalogAdmin() {

        int pilihan;

        do {
            System.out.println("\n========== KATALOG PRODUK ==========");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Perbarui Produk");
            System.out.println("0. Kembali");

            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tampilProduk();
                    break;

                case 2:
                    tambahProduk();
                    break;

                case 3:
                    perbaruiProduk();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // MENAMPILKAN PRODUK
    static void tampilProduk() {

        System.out.println("\n========== DAFTAR PRODUK ==========");

        if (jumlahProduk == 0) {
            System.out.println("Belum ada produk.");
            return;
        }

        for (int i = 0; i < jumlahProduk; i++) {
            System.out.println("----------------------------------");
            System.out.println("Nomor  : " + (i + 1));
            System.out.println("Nama   : " + namaProduk[i]);
            System.out.println("Bahan  : " + bahanProduk[i]);
            System.out.println("Harga  : Rp" + String.format("%,.0f", hargaProduk[i]));
            System.out.println("Stok   : " + stokProduk[i]);
        }
    }

    // MENAMBAH PRODUK
    static void tambahProduk() {

        if (jumlahProduk >= namaProduk.length) {
            System.out.println("Kapasitas produk sudah penuh!");
            return;
        }

        System.out.println("\n========== TAMBAH PRODUK ==========");

        System.out.print("Nama Produk: ");
        String nama = input.nextLine();

        System.out.print("Bahan Produk: ");
        String bahan = input.nextLine();

        double harga = bacaDouble("Harga Produk: Rp");
        int stok = bacaInt("Jumlah Stok: ");

        if (nama.trim().isEmpty() || bahan.trim().isEmpty()
                || harga <= 0 || stok < 0) {
            System.out.println("Data produk tidak valid!");
            return;
        }

        namaProduk[jumlahProduk] = nama;
        bahanProduk[jumlahProduk] = bahan;
        hargaProduk[jumlahProduk] = harga;
        stokProduk[jumlahProduk] = stok;

        jumlahProduk++;

        System.out.println("Produk berhasil ditambahkan!");
    }

    // MEMPERBARUI PRODUK
    static void perbaruiProduk() {

        tampilProduk();

        if (jumlahProduk == 0) {
            return;
        }

        int pilihan = bacaInt("Pilih nomor produk: ");

        if (pilihan < 1 || pilihan > jumlahProduk) {
            System.out.println("Produk tidak ditemukan!");
            return;
        }

        int index = pilihan - 1;

        System.out.print("Nama Produk Baru: ");
        String nama = input.nextLine();

        System.out.print("Bahan Produk Baru: ");
        String bahan = input.nextLine();

        double harga = bacaDouble("Harga Baru: Rp");
        int stok = bacaInt("Stok Baru: ");

        if (nama.trim().isEmpty() || bahan.trim().isEmpty()
                || harga <= 0 || stok < 0) {
            System.out.println("Data produk tidak valid!");
            return;
        }

        namaProduk[index] = nama;
        bahanProduk[index] = bahan;
        hargaProduk[index] = harga;
        stokProduk[index] = stok;

        System.out.println("Produk berhasil diperbarui!");
    }

    // LAPORAN TRANSAKSI
    static void laporanTransaksi() {

        System.out.println("\n========== LAPORAN TRANSAKSI ==========");

        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalBerat = 0;
        double totalNilai = 0;

        for (int i = 0; i < jumlahTransaksi; i++) {

            int index = cariNasabah(idTransaksi[i]);

            System.out.println("----------------------------------");
            System.out.println("Transaksi ke : " + (i + 1));
            System.out.println("ID Nasabah   : " + idTransaksi[i]);

            if (index != -1) {
                System.out.println("Nama         : " + namaNasabah[index]);
            }

            System.out.println("Tanggal      : " + tanggalTransaksi[i]);
            System.out.println("Jenis Sampah : " + jenisTransaksi[i]);
            System.out.println("Berat        : " + beratTransaksi[i] + " kg");
            System.out.println("Nilai        : Rp" + String.format("%,.0f", nilaiTransaksi[i]));

            totalBerat += beratTransaksi[i];
            totalNilai += nilaiTransaksi[i];
        }

        System.out.println("----------------------------------");
        System.out.println("Total Transaksi : " + jumlahTransaksi);
        System.out.println("Total Berat     : " + totalBerat + " kg");
        System.out.println("Total Nilai     : Rp" + String.format("%,.0f", totalNilai));
    }

    // STATISTIK BANK SAMPAH
    static void statistik() {

        double totalBerat = 0;
        double totalNilai = 0;

        for (int i = 0; i < jumlahTransaksi; i++) {
            totalBerat += beratTransaksi[i];
            totalNilai += nilaiTransaksi[i];
        }

        System.out.println("\n========== STATISTIK BANK SAMPAH ==========");
        System.out.println("Jumlah Nasabah     : " + jumlahNasabah);
        System.out.println("Jumlah Transaksi   : " + jumlahTransaksi);
        System.out.println("Total Sampah       : " + totalBerat + " kg");
        System.out.println("Total Nilai Setoran: Rp" + String.format("%,.0f", totalNilai));
        System.out.println("Jumlah Produk      : " + jumlahProduk);
    }

    // MENU NASABAH
    static void menuNasabah(int index) {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("          MENU NASABAH");
            System.out.println("==================================");
            System.out.println("Selamat datang, " + namaNasabah[index]);
            System.out.println("1. Profil Saya");
            System.out.println("2. Informasi Sampah");
            System.out.println("3. Saldo Tabungan");
            System.out.println("4. Riwayat Setoran");
            System.out.println("5. Katalog Produk");
            System.out.println("6. Informasi Operasional");
            System.out.println("7. Keluar");
            System.out.println("==================================");

            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    profilNasabah(index);
                    break;

                case 2:
                    tampilHargaSampah();
                    break;

                case 3:
                    tampilSaldo(index);
                    break;

                case 4:
                    riwayatNasabah(index);
                    break;

                case 5:
                    tampilProduk();
                    break;

                case 6:
                    informasiOperasional();
                    break;

                case 7:
                    System.out.println("Anda telah keluar dari akun nasabah.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 7);
    }

    // PROFIL NASABAH
    static void profilNasabah(int index) {

        System.out.println("\n========== PROFIL SAYA ==========");
        System.out.println("ID Nasabah : " + idNasabah[index]);
        System.out.println("Nama       : " + namaNasabah[index]);
        System.out.println("Telepon    : " + teleponNasabah[index]);
        System.out.println("Alamat     : " + alamatNasabah[index]);
    }

    // SALDO NASABAH
    static void tampilSaldo(int index) {

        System.out.println("\n========== SALDO TABUNGAN ==========");
        System.out.println("Nama Nasabah : " + namaNasabah[index]);
        System.out.println("Saldo Anda   : Rp"
                + String.format("%,.0f", saldoNasabah[index]));
    }

    // RIWAYAT SETORAN NASABAH
    static void riwayatNasabah(int index) {

        System.out.println("\n========== RIWAYAT SETORAN ==========");

        boolean ditemukan = false;
        double totalBerat = 0;
        double totalNilai = 0;

        for (int i = 0; i < jumlahTransaksi; i++) {

            if (idTransaksi[i].equalsIgnoreCase(idNasabah[index])) {

                ditemukan = true;

                System.out.println("----------------------------------");
                System.out.println("Tanggal      : " + tanggalTransaksi[i]);
                System.out.println("Jenis Sampah : " + jenisTransaksi[i]);
                System.out.println("Berat        : " + beratTransaksi[i] + " kg");
                System.out.println("Nilai        : Rp"
                        + String.format("%,.0f", nilaiTransaksi[i]));

                totalBerat += beratTransaksi[i];
                totalNilai += nilaiTransaksi[i];
            }
        }

        if (ditemukan) {
            System.out.println("----------------------------------");
            System.out.println("Total Berat Setoran : " + totalBerat + " kg");
            System.out.println("Total Nilai Setoran : Rp"
                    + String.format("%,.0f", totalNilai));
        } else {
            System.out.println("Anda belum memiliki riwayat setoran.");
        }
    }

    // INFORMASI OPERASIONAL
    static void informasiOperasional() {

        System.out.println("\n========== INFORMASI OPERASIONAL ==========");
        System.out.println("Nama       : Bank Sampah");
        System.out.println("Hari       : Senin - Sabtu");
        System.out.println("Jam Buka   : 08.00 - 16.00 WIB");
        System.out.println("Hari Libur : Minggu dan tanggal merah");
        System.out.println("Alamat     : Yogyakarta");
    }

    // METHOD UTAMA
    public static void main(String[] args) {

        isiDataAwal();

        System.out.println("==================================");
        System.out.println("     SISTEM INFORMASI BANK SAMPAH");
        System.out.println("==================================");

        menuUtama();

        input.close();
    }
}
