package dasar.pkg9_lksegitiga;

import java.util.Scanner;

public class LKSegitiga {
    public static void main(String[] args) {
        // Luas dan Keliling Segitiga sama sisi
        /*
        Luas = 1/2 * a * t
        Keliling = jumlah seluruh sisi
        */


        double l, k, a, t, s;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan a = ");
        a = input.nextDouble();
        System.out.print("Masukkan t = ");
        t = input.nextDouble();

        s = a;
        l = 0.5 * (a * t);
        k = s + s + s;

        System.out.println("Luas & Keliling Segitiga");

        System.out.println("L = 0.5 x a x t");
        System.out.println("L = " + 0.5 + " x " + a + " x " + t);
        System.out.println("L = " + l + "\n");

        System.out.println("K = s + s + s");
        System.out.println("K = " + a + " + " + a + " + " + a);
        System.out.println("K = " + k);

    }

}
