
package PBO9_pertemuan9.No1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");

        DuaKaki h2 = new DuaKaki();
        EnamKaki h6 = new EnamKaki();
        EmpatKaki h4 = new EmpatKaki();
        DelapanKaki h8 = new DelapanKaki();

        h2.info(); h6.info(); h4.info(); h8.info();

        System.out.println("\nContoh hewan:");
        System.out.print("Hewan berkaki dua: ");   h2.contoh();
        System.out.print("Hewan berkaki enam: ");  h6.contoh();
        System.out.print("Hewan berkaki empat: "); h4.contoh();
        System.out.print("Hewan berkaki delapan: "); h8.contoh();
    }
}

