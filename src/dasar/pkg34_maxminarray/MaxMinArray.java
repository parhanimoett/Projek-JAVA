package dasar.pkg34_maxminarray;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class MaxMinArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Mau berapa nilai? : ");
        int jml = sc.nextInt();
        Integer a [] = new Integer[jml];
        

        for (int i = 0; i < jml; i++) {
            System.out.print("Masukkan nilai ke - " + (i + 1) + " : ");
            a[i] = sc.nextInt();
        }
        
        int max = Collections.max(Arrays.asList(a));
        int min = Collections.min(Arrays.asList(a));
        
        System.out.print("Deret angka : ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("Angka Max : " + max);
        System.out.println("Angka Min : " + min);
    }


}
