
package PBO9_pertemuan9.No6;

class Games2 extends Produk2 {
    int waktuMain;

    Games2(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Game: " + judul + " | Developer: " + penulis +
                           " | Waktu Main: " + waktuMain + " jam");
    }
}