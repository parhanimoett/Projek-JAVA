package dasar.pkg20_predikatifelse;

import java.util.Scanner;

public class PredikatIfElse {
    public static void main(String[] args) {
        double nilai;
        String predikat = null;
        System.out.println("----- Predikat Nilai -----");
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan Nilai : ");
        nilai = sc.nextDouble();

        if(nilai >100 || nilai <0){
            predikat = "Silahkan input nilai 0 - 100 ";
        }else if(nilai >= 85 && nilai <= 100){
            predikat = "A (Sangat Baik)";
        }else if (nilai >= 70 && nilai <= 85){
            predikat = "B (Baik)";
        }else if (nilai >= 55 && nilai < 70){
            predikat = "C (Cukup)";
        }else {
           predikat = "D (Kurang)";
        }

        System.out.println("Nilai \t\t: " + nilai);
        System.out.println("Predikat \t: " + predikat);

    }

}
