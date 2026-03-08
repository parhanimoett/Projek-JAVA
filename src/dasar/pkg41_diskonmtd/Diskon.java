package dasar.pkg41_diskonmtd;

import java.util.Scanner;

public class Diskon {

    public static double diskon (double h, double d){
        double x = h * (d/100);
        double hasil = h - x;
        return hasil;
    }

    public static void Tdiskon (double h, double d){
        System.out.println("Harga barang : Rp. " + h );
        System.out.println("Diskon : " + d + " %" );
        System.out.println("-------------------------------------");
        System.out.println("Total bayar : Rp. " + diskon (h,d));
    }


    public static void main(String[] args) {
        double harga, diskon, x;
        System.out.println("----- Menghitung diskon belanja -----");
        Scanner sc = new Scanner (System.in);
        System.out.print("Input harga : Rp. ");
        harga = sc.nextDouble();

        if (harga > 500000){
            diskon = 15;
        }else if (harga >=100000){
            diskon = 10;
        }else{
            diskon = 0;
        }

        System.out.println("-------------------------------------");
        
        Tdiskon(harga,diskon);
    }

}
