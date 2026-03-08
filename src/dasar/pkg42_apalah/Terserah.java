package dasar.pkg42_apalah;

import java.util.Scanner;

public class Terserah{
    public static void main(String[] args) {
        int jml;
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan angka : ");
        jml = sc.nextInt();
        int x [] = new int [jml];
        int maks = 0;
        int min = 100000;

        for (int i = 0; i < jml; i++) {
            System.out.print("Angka ke - " + (i + 1) + " : ");
            x[i] = sc.nextInt();
        }

        System.out.println("--------------------------");
        System.out.print("[ ");

        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + "  ");
        }

            System.out.print("]");
            System.out.println();
            System.out.println("--------------------------");
        
        for (int i = 0; i < x.length; i++) {
            maks = Math.max(maks, x[i]);
            min = Math.min(min, x[i]);
            
        }

        System.out.println("Nilai maksimum : " + maks);
        System.out.println("Nilai minimum  : " + min);
    }

}
