package dasar.pkg20_predikatifelse;

import java.util.Scanner;

public class LatihanPercabangan {
    public static void main(String[] args) {
        int pilihan, harga = 0, porsi ;
        String menu = null;
        System.out.println("-----Menu Makanan-----");
        System.out.println("1. Bakso \n2. Mie Ayam \n3. Seblak");
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Pilihan : ");
        pilihan = sc.nextInt();
        
        if(pilihan == 1){
            menu = "Bakso";
            harga = 8000;
        }else if(pilihan == 2){
            menu = "Mie Ayam";
            harga = 10000;
        }else if(pilihan == 3){
            menu = "Seblak";
            harga = 6000;
        }

        if(menu == null){
            System.out.println("Pilihan salah.");
        }else{
            System.out.print("Jml porsi : ");
        porsi = sc.nextInt();
        System.out.println("=====================");
        System.out.println("Menu yang di pesan");
        System.out.println(menu + " - Rp. " + harga + "/porsi");
        harga = harga * porsi;
        System.out.print("Total harga Rp. " + harga);
        }
        
        
    }

}
