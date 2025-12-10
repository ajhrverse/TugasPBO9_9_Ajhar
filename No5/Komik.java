
package PBO9_pertemuan9.No5;
class Komik extends Produk {

    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Komik: " + judul + " | Penulis: " + penulis);
    }
}