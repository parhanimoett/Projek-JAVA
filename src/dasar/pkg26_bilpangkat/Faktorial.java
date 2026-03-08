package dasar.pkg26_bilpangkat;

import java.util.Scanner;

public class Faktorial {
    public static void main(String[] args) {
        int angka;
        
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan Angka : ");
        angka = sc.nextInt();
        int hasil = angka;
        System.out.print(angka + "! : ");
        for (int i = angka; i > 0; i--) {
            System.out.print(i);
            if (i > 1){
                System.out.print(" x ");
            }
            if( angka != i){
                hasil *= i;
            }
            
        }System.out.println();
        System.out.println("   : " + hasil);
    }

}
