package dasar.pkg16_ternarypredikat;

import java.util.Scanner;

public class PredikatTernary {
    public static void main(String[] args) {
        int nilai;
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai : ");
        nilai = sc.nextInt();
        String predikat =
                        nilai >= 9 ? "Amat Baik":
                        nilai >= 7 ? "Baik":
                        nilai >= 5 ? "Cukup":
                        "Kurang";

        System.out.println("Predikat Kamu "+ predikat);
    }

}
