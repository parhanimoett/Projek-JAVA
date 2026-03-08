package dasar.pkg33_ratarataarray;

import java.util.Scanner;

public class RerataArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        System.out.println("----- Menghitung rata - rata -----");
        System.out.print("Berapa nilai? : ");
        int jml = sc.nextInt();
        int a [] = new int [jml];
        double total = 0;
        double r = 0;
        System.out.println("------------------------------------");
        
        for (int i = 0; i < jml; i++) {
            System.out.print("Masukkan nilai ke - " + (i + 1) + " : " );
            a[i] =sc.nextInt();
            
        }
        System.out.println("------------------------------------");
        System.out.println("Output : ");

        for (int i = 0; i < jml; i++) {
            total += a[i];
            r = total / jml;
        }
        System.out.println("Total  : " + total);
        System.out.println("Rerata : " + r);
        
    }

}
