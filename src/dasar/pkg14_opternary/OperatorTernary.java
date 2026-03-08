package dasar.pkg14_opternary;

import java.util.Scanner;

public class OperatorTernary {
    public static void main(String[] args) {
        /*
        [data-type] nama = [kondisi]?"Terpenuhi":"Tdk Terpenuhi"
        */

        int nilai;
        int kkm = 75;
        System.out.println("Apakah Anda Lulus?");
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai : ");
        nilai = input.nextInt();
        String hasil = nilai >= kkm?"Lulus":"Tdk Lulus";
        System.out.println("Anda dinyatakan " + hasil);


        
       
    }

}
