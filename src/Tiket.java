import java.util.Scanner;

public class Tiket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=====Menu=====");
        System.out.println("1. Anak-anak (0-12)");
        System.out.println("2. Remaja (13-17)");
        System.out.println("3. Dewasa (18-59)");
        System.out.println("4. Lansia (>=60)");
        System.out.println("==========");

        System.out.print("(Jumlah Anak-anak)");
        int jmlAnak = sc.nextInt();
        System.out.print("(Jumlah Remaja)");
        int jmlRemaja = sc.nextInt();
        System.out.print("(Jumlah Dewasa)");
        int jmlDewasa = sc.nextInt();
        System.out.print("(Jumlah Lansia)");
        int jmlLansia = sc.nextInt();
        /**
         * Anak-anak (0-12): Rp 10.000
         * Remaja (13-17): Rp 15.000
         * Dewasa (18-59): Rp 25.000
         * Lansia (60 tahun ke atas): Gratis
         */

         int totalAnak =  jmlAnak * 10000;
         int totalRemaja =  jmlRemaja * 15000;
         int totalDewasa =  jmlDewasa * 25000;

         int totalHarga = totalAnak + totalRemaja + totalDewasa;

         int diskon = 0;

         if(totalHarga > 100000){
            diskon = 5;
         }
         
         int jmlDiskon = (diskon + totalHarga)/100;
         int totalBayar = totalHarga - jmlDiskon;

         System.out.println("Anak-anak" + jmlAnak + "*10000 =" + totalAnak);
         System.out.println("Remaja" + jmlRemaja + "*15000 =" + totalRemaja);
         System.out.println("Dewasa" + jmlDewasa + "*25000 =" + totalDewasa);
         System.out.println("Lansia :" + jmlLansia + "* 0 = 0");
         System.out.println("Total Harga :" + totalHarga);
         System.out.println("Diskon :" + jmlDiskon);
         System.out.println("Total Bayar :" + totalBayar);

    }
}
