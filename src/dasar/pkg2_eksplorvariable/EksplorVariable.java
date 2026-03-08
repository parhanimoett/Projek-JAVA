package dasar.pkg2_eksplorvariable;

import java.util.Scanner;

public class EksplorVariable {
    public static void main(String[] args) {
        String NamaDepan, NamaBelakang, NamaLengkap;
        Scanner input = new Scanner (System.in);
        System.out.print("Nama Depan \t: ");
        NamaDepan = input.nextLine();
        System.out.print("Nama Belakang \t: ");
        NamaBelakang = input.nextLine();

        System.out.println("=============================");

        NamaLengkap = NamaDepan + " " + NamaBelakang;
        System.out.println("Nama Lengkap Anda Adalah : " + NamaLengkap);
        System.out.println("Terimakasih Banyak ❤️");

    }
}
