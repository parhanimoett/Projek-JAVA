package dasar.pkg4_latihaninput;

import java.util.Scanner;

public class LatihanInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama, alamat;
        int umur;

        System.out.print("Nama \t: ");
        nama = input.nextLine ();
        System.out.print("Alamat \t: ");
        alamat = input.nextLine ();
        System.out.print("Umur \t: ");
        umur = input.nextInt ();

        System.out.println("=====================");
        System.out.println(nama + " lahir di " + alamat);
        System.out.println("Berumur " + umur + " tahun");
        


    }
}
