// Semua array, batas nilai, dan data contoh
public class Data {

    // BATAS NILAI INPUT
    static final double MAKS_BERAT = 1000;
    static final int MAKS_HARGA_SAMPAH = 100000;
    static final int MAKS_HARGA_PRODUK = 10000000;
    static final int MAKS_STOK = 10000;

    // BATAS KATEGORI NASABAH (total berat setoran dalam kg)
    static final double BATAS_EMAS = 20;
    static final double BATAS_PERAK = 10;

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
    static String[] idNasabahTransaksi = new String[500];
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

        // DATA AWAL TRANSAKSI (indeks nasabah, indeks jenis, berat, tanggal)
        Transaksi.simpanTransaksi(0, 0, 12.0, "2026-11-02");
        Transaksi.simpanTransaksi(0, 1, 10.0, "2026-11-09");
        Transaksi.simpanTransaksi(1, 2, 8.0, "2026-11-10");
        Transaksi.simpanTransaksi(1, 0, 4.0, "2026-11-16");
        Transaksi.simpanTransaksi(2, 3, 3.5, "2026-11-17");
        Transaksi.simpanTransaksi(3, 1, 2.5, "2026-11-23");
    }
}
