package dasar.pkg21_switch;

import java.util.Scanner;

public class LatihanSwitchCase {
    public static void main(String[] args) {
        int pil, porsi, harga = 0;
        System.out.println("----- Pilih Menu -----");
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Bakso \n2. Mie Ayam \n3. Seblak");
        System.out.print("Pilih menu : ");
        pil = sc.nextInt();

        switch(pil){
            case 1:
                System.out.print("Porsi : ");
        porsi = sc.nextInt();
                System.out.println("Bakso - Rp. 15000 /porsi");
                harga = 15000 * porsi;
                System.out.println("Total bayar : " + harga);
                break;
            case 2:
                System.out.print("Porsi : ");
        porsi = sc.nextInt();
                System.out.println("Mie Ayam - Rp. 12000 /porsi");
                harga = 12000 * porsi;
                System.out.println("Total bayar : " + harga);
                break;
            case 3:
                System.out.print("Porsi : ");
        porsi = sc.nextInt();
                System.out.println("Seblak - Rp. 10000 /porsi");
                harga = 10000 * porsi;
                System.out.println("Total bayar : " + harga);
                break;
            default:
                System.out.println("Pil salah");
        }
        
        
    }

}
