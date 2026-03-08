package dasar.pkg28_nilaimaxmin;

import java.util.Scanner;

public class NilaiMaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jml, angka, max = 0, min = 100000 ;
        System.out.print("Jumlah angka : ");
        jml = sc.nextInt();

        System.out.println("-------------------------");

        for (int i = 1; i <= jml; i++) {
            System.out.print("Angka ke - " + i + " : ");
            angka = sc.nextInt();
            if (angka > max){
                max = angka;
            }
            if (angka < min){
                min = angka;
            }
        }

        System.out.println("---------------------------");
        System.out.println("Nilai Max : " + max);
        System.out.println("Nilai Min : " + min);
    }
    

}
