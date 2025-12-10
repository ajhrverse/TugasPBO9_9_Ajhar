
package PBO9_pertemuan9.No1;

class Hewan {
    String jenis;

    Hewan(String jenis) {
        this.jenis = jenis;
    }

    void info() {
        System.out.println("Hewan berkaki " + jenis);
    }
}