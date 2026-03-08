package dasar.pkg22_loopfor;

import java.util.Scanner;

public class Loopingfor {
    public static void main(String[] args) {
        int awal, akhir;
       System.out.println("----- Range Angka -----");
       Scanner sc = new Scanner (System.in);
       System.out.print("Awal  : ");
       awal = sc.nextInt();
       System.out.print("Akhir : ");
       akhir = sc.nextInt();

       for (int i = awal; i <= akhir; i++) {
           System.out.println(i);
       }
    }

}
