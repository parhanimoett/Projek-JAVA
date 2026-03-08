package dasar.pkg6_lkpersegi;

import java.util.Scanner;

public class LKPersegi {
    public static void main(String[] args) {
        //Menghitung luas persegi
        /*
        L = s x s
        K = 4 x s
        */

        int s;
        System.out.println("Mengitung Luas dan Keliling Persegi");
        System.out.println("==================================");
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Sisi : ");
        s = input.nextInt();

        //Luas Persegi
        System.out.println("L = s x s");
        System.out.println("L = " + s + " x " + s);
        System.out.println("L = " + s * s + " cm\u00B2" + "\n");


        //Keliling Persegi
        System.out.println("K = 4 x s");
        System.out.println("K = " + 4 + " x " + s + " cm ");
        System.out.println("K = " + 4 * s + " cm ");
        
    }
}
