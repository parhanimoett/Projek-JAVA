package dasar.pkg7_lkpersegipanjang;

import java.util.Scanner;

public class LKPersegiPanjang {
    public static void main(String[] args) {
        //Menghitung Luas dan Keliling Persegi Panjang
        /*
        Ls = P x L
        K = 2 x (P + L) = 2P + 2L
        */

        int P, L;
        Scanner input = new Scanner (System.in);
        System.out.print("Masukkan P = ");
        P = input.nextInt();
        System.out.print("Masukkan L = ");
        L = input.nextInt();

        System.out.println("Ls & K Persegi Panjang");
        System.out.println("==========================");
        System.out.println("P = " + P);
        System.out.println("L = " + L + "\n");

        //Keliling Persegi Panjang
        System.out.println("K = 2 x (P + L)"); 
        System.out.println("K = " + "2 x " + "(" + P + " + " + L + ")");
        System.out.println("K = " + 2 * (P + L) + "\n");

        //Luas Persegi Panjang
        System.out.println("Ls = P x L"); 
        System.out.println("Ls = " + P + " x " + L );
        System.out.println("Ls = " + P * L);
    }

}
