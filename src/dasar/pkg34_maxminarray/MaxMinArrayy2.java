package dasar.pkg34_maxminarray;

import java.util.Scanner;

public class MaxMinArrayy2 {
    public static void main(String[] args) {
           int jml, max = 0, min = 100000;
           
           Scanner sc = new Scanner (System.in);
           System.out.print("Masukkan Angka : ");
           jml = sc.nextInt();
           int a [] = new int [jml];

           for (int i = 0; i < jml; i++) {
               System.out.print("Masukkan angka ke - " + (i + 1) + " : ");
               a[i] = sc.nextInt();
           }

           System.out.print("Deret angka : ");
           for (int i = 0; i < jml; i++) {
               System.out.print(a[i] + " ");
               if (a[i] > max){
                max = a[i];
               }
               if (a[i] < min){
                min = a[i];
               }
           }

           System.out.println();
           System.out.println("Nilai Max : " + max);
           System.out.println("Nilai Min : " + min);



    }

}
