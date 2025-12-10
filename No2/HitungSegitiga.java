
package PBO9_pertemuan9.No2;

class HitungSegitiga extends Segitiga {
    HitungSegitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    void tampil() {
        System.out.println("Luas Segitiga = " + hitungLuas());
    }
}