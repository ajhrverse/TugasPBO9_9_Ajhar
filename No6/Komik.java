
package PBO9_pertemuan9.No6;

class Komik2 extends Produk2 {
    int jumlahHalaman;

    Komik2(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("Komik: " + judul + " | Penulis: " + penulis +
                           " | Halaman: " + jumlahHalaman);
    }
}