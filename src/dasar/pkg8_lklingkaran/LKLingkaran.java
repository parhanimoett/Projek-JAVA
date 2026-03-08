package dasar.pkg8_lklingkaran;

import java.util.Scanner;

public class LKLingkaran {
    public static void main(String[] args) {
        //Luas dan Keliling Lingkaran
        /*
        Luas = phi x r x r
        Keliling = phi x diameter
        d = 2 x r
        */
        double l, k, r, d;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan r = ");
        r = input.nextDouble();

        System.out.println("L & K Lingkaran");

        final double phi = 3.14;
        d = 2 * r;
        l = phi * r * r;
        k = phi * d;

        System.out.println("L = phi x r x r");
        System.out.println("L = " + phi + " x " + r + " x " + r);
        System.out.println("L = " + phi * r * r + "\n");

        System.out.println("L = phi x d");
        System.out.println("L = phi x 2 x r ");
        System.out.println("L = " + phi + " x " + 2 + " x " + r);
        System.out.println("L = " + phi * 2* r + "");

        
    }

}
