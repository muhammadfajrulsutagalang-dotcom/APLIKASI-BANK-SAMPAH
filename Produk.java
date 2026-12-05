// Katalog produk daur ulang
public class Produk {

    // MENU KATALOG ADMIN
    static void menuKatalogAdmin() {

        int pilihan;

        do {
            System.out.println("\n========== KATALOG PRODUK ==========");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Perbarui Produk");
            System.out.println("0. Kembali");

            pilihan = Utilitas.bacaInt("Pilih menu: ");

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

        if (Data.jumlahProduk == 0) {
            System.out.println("Belum ada produk.");
            return;
        }

        for (int i = 0; i < Data.jumlahProduk; i++) {
            System.out.println("----------------------------------");
            System.out.println("Nomor  : " + (i + 1));
            System.out.println("Nama   : " + Data.namaProduk[i]);
            System.out.println("Bahan  : " + Data.bahanProduk[i]);
            System.out.println("Harga  : " + Utilitas.formatRupiah(Data.hargaProduk[i]));
            System.out.println("Stok   : " + Data.stokProduk[i]
                    + " (" + Kategori.tentukanStatusStok(Data.stokProduk[i]) + ")");
        }
    }

    // MENAMBAH PRODUK
    static void tambahProduk() {

        if (Data.jumlahProduk >= Data.namaProduk.length) {
            System.out.println("Kapasitas produk sudah penuh!");
            return;
        }

        System.out.println("\n========== TAMBAH PRODUK ==========");

        isiDataProduk(Data.jumlahProduk);
        Data.jumlahProduk++;
        FileData.simpanData();

        System.out.println("Produk berhasil ditambahkan!");
    }

    // MEMPERBARUI PRODUK
    static void perbaruiProduk() {

        tampilProduk();

        if (Data.jumlahProduk == 0) {
            return;
        }

        int pilihan = Utilitas.bacaIntRentang("Pilih nomor produk: ", 1, Data.jumlahProduk);

        isiDataProduk(pilihan - 1);
        FileData.simpanData();

        System.out.println("Produk berhasil diperbarui!");
    }

    // MENGISI DATA PRODUK (DIPAKAI SAAT TAMBAH DAN PERBARUI)
    static void isiDataProduk(int index) {
        Data.namaProduk[index] = Utilitas.bacaTeks("Nama Produk: ");
        Data.bahanProduk[index] = Utilitas.bacaTeks("Bahan Produk: ");
        Data.hargaProduk[index] = Utilitas.bacaIntRentang("Harga Produk (tanpa titik): Rp", 1, Data.MAKS_HARGA_PRODUK);
        Data.stokProduk[index] = Utilitas.bacaIntRentang("Jumlah Stok: ", 0, Data.MAKS_STOK);
    }
}
