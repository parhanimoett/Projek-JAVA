package dasar.pkg26_bilpangkat;

import java.util.Scanner;

public class BilanganPangkat {
    public static void main(String[] args) {
        int bil, pangkat, hasil;
        System.out.println("----- Bilangan Pangkat -----");
        Scanner sc = new Scanner (System.in);
        System.out.print("Bilangan : ");
        bil = sc.nextInt ();
        System.out.print("Pangkat  : ");
        pangkat = sc.nextInt ();
        hasil = bil;
        System.out.println("-------------------------");

        for (int i = 1; i < pangkat; i++) {
            hasil *= bil;
        }
        System.out.println("Hasil    : " + hasil);
    }

}
