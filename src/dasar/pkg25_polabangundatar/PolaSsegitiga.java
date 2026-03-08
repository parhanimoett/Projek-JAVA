package dasar.pkg25_polabangundatar;

import java.util.Scanner;

public class PolaSsegitiga {
    public static void main(String[] args) {
        int jml;
        System.out.println("Mau Seberapa Gede Segitiganya?");
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan angka : ");
        jml = sc.nextInt();
        System.out.println("-----------------------" + "\n");
        for (int i = 1; i <= jml; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println("* ");
        }
    }

}
