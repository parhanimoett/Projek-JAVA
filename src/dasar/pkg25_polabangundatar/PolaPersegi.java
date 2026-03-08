package dasar.pkg25_polabangundatar;

import java.util.Scanner;

public class PolaPersegi {
    public static void main(String[] args) {
        int jml;
        Scanner sc = new Scanner (System.in);
        System.out.print("Mau seberapa banyak : ");
        jml = sc.nextInt();
        System.out.println("----- angka -----");
        
        for (int i = 1; i <= jml; i++) {
            for (int j = 1; j < jml; j++) {
                System.out.print("*   ");
            }
            System.out.println("*   ");
        }
        System.out.println();
    }

}
