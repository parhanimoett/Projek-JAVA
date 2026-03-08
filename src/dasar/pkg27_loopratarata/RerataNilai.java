package dasar.pkg27_loopratarata;

import java.util.Scanner;

public class RerataNilai {
    public static void main(String[] args) {
        int jml;
        Scanner sc = new Scanner(System.in);
        System.out.print("Mau berapa nilai? : ");
        jml = sc.nextInt();
        double nilai, total = 0, r = 0;
        for (int i = 1; i <= jml; i++) {
            System.out.print("nilai ke - " + i + " : ");
            nilai = sc.nextDouble();
            total += nilai;
            r = total/jml;

        }

        System.out.println("Total  : " + total);
        System.out.println("Rerata : " + r);
    }

}
