
package PBO9_pertemuan9.No5;

class Games extends Produk {

    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Game: " + judul + " | Developer: " + penulis);
    }
}