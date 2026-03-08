package dasar.pkg19_ketuntasanifelse;

import java.util.Scanner;

public class IfElseTuntas {
    public static void main(String[] args) {
        double MTK, Fisika, Kimia, Informatika, r;
        System.out.println("Kelulusan Nilai Akhir");
        Scanner sc = new Scanner(System.in);
        System.out.print("1. MTK : ");
        MTK = sc.nextDouble();
        System.out.print("2. Fisika : ");
        Fisika = sc.nextDouble();
        System.out.print("3. Kimia : ");
        Kimia = sc.nextDouble();
        System.out.print("4. Informatika : ");
        Informatika = sc.nextDouble();

        r = (MTK + Fisika + Kimia + Informatika)/4;

        if (r >= 75 && r <= 100){
            System.out.println("Selamat Anda Dinyatakan LULUS");
            System.out.println("Dengan rata - rata nilai : " + r);
        }else{
            System.out.println("Mohon Maaf anda tidak lulus");
            System.out.println("Silahkan Hubungi Guru Mapel Untuk Melakukan Remedial");
        }
        return;
    }

}
