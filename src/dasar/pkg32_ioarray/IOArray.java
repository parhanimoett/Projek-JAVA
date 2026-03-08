package dasar.pkg32_ioarray;

import java.util.Scanner;

public class IOArray {
    public static void main(String[] args) {
        
        

        Scanner sc = new Scanner (System.in);
        
        
        System.out.println("Input : ");
        System.out.print("Masukkan indeks : ");
        int jml_indeks = sc.nextInt();
        int a [] = new int[jml_indeks];
        
        System.out.println("----------------------");

        for (int i = 0; i < jml_indeks; i++) {
            System.out.print("Indeks ke - " + i + " : ");
            a [i] = sc.nextInt();
        }

        System.out.println("----------------------");
        System.out.println("Output : ");

        for (int i = 0; i < jml_indeks; i++) {
            System.out.print(a[i] + " ");
        }
        
        

        
        // System.out.println(a[0]);
        // System.out.println(a[1]);
        // System.out.println(a[2]);
    }

}
