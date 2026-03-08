package dasar.pkg18_nestedif;

import java.util.Scanner;

public class NestedIf {
    public static void main(String[] args) {
        System.out.println("----- Aneka Mie Ayam -----");
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Mie Ayam Pangsit \n2. Mie Ayam Pedas Manis");

        int pilihan, porsi;
        System.out.print("Pil \t: ");
        pilihan = sc.nextInt();
        System.out.print("Porsi \t: ");
        porsi = sc.nextInt();
        String menu = null;
        int harga = 0, diskon = 0;


        if (pilihan == 1){
            menu = "Mie Ayam Pangsit";
            harga = 15000;
            if(porsi >= 15){
                System.out.println("Anda Mendapatkan Bonus 1 unit Mobil");
            } else{
                System.out.println("Min pembelian 15 akan mendapat hadiah");
            }
            
        }else if (pilihan == 2){
            menu = "Mie Ayam Pedas Manis";
            harga = 12000;
            if(porsi >= 10){
                diskon = 10 * (harga * porsi)/100;
                System.out.println("Diskon 10% - Rp. " + diskon);
            }else{
                System.out.println("Diskon 10% min pembeliaan 10 porsi");
            }
        }
        if(menu == null){
            System.out.println("Mohon maaf pilihan tidak tersedia");
        }else{
            System.out.println("================================");
        System.out.println("Menu yang dipesan : ");
        System.out.println(menu);
        System.out.println("Jml porsi : " + porsi);
        System.out.println(menu + " - Rp. " + harga + " /porsi");
        System.out.println("Total yang di bayar : Rp. "  + harga * porsi);
        System.out.println("Diskon 10% : " + harga * porsi + " - " + diskon);
        System.out.println("Total Akhir: " + (harga * porsi - diskon));
        }
        
    }

}
