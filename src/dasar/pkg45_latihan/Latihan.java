package dasar.pkg45_latihan;

import java.util.Scanner;

public class Latihan {
    public static void main(String[] args) {
        String tglLahir; 
        Scanner sc = new Scanner (System.in);

        String ttl;
        System.out.print("Input TTL : ");
        ttl = sc.nextLine();

        System.out.println();
       
        String split [] = ttl.split(", ");


        String split_ []= split[1].split(" ");

        
        String tgl = split_[0];
        String bln = split_[1];
        String thn = split_[2];
        String tmpt = split[0];

        System.out.println("Kamu lahir pada : ");

        System.out.println("Tempat\t: " + tmpt);
        System.out.println("Tanggal\t: " + tgl);
        System.out.println("Bulan \t: " + bln);
        System.out.println("Tahun \t: " + thn);


        System.out.println("------------------------");
        System.out.println("[" + ttl + "]");
    }

}
