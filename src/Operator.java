import java.util.Scanner;

public class Operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("isiskan bilangan 1 :");
        int bil1 = sc.nextInt();
        System.out.print("isikan bilangan 2 :");
        int bil2 = sc.nextInt(); 
        //operator aritmatika

        int hasiljumlah = bil1 + bil2;
        int hasilpengurangan = bil1 - bil2;
        int hasilkali = bil1 * bil2;
        double hasilbagi = (double) bil1 / bil2;
        int hasilmoduls = bil1 % bil2;
        System.out.println("hasil penjumlahan :" + hasiljumlah);
        System.out.println("hasil pengurangan :" + hasilpengurangan);
        System.out.println("hasil perkalian :" + hasilkali);
        System.out.println("hasil pembagian :" + hasilbagi);
        System.out.println("hasil moduls :" + hasilmoduls);
    }
}