import java.util.Scanner;

public class DisneyIsland {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan umur anak (tahun): ");
        String umurStr = input.next().replace(",", "."); // ubah koma jadi titik (misal 1,5 jadi 1.5)
        double umur = Double.parseDouble(umurStr);

        // Kalau umur < 1 langsung dilarang masuk
        if (umur < 1) {
            System.out.println("Dilarang masuk");
            input.close();
            return;
        }

        int tarif;

        
        if (umur >= 10) {
            tarif = 80000;
            System.out.println("Tarif: Rp " + tarif);
        } else {
            // Input tinggi hanya kalau umur < 10
            System.out.print("Masukkan tinggi anak (cm): ");
            int tinggi = input.nextInt();

            // Logika aturan tarif
            if (umur < 3) {
                tarif = 30000;
                if (umur >= 2 && tinggi > 70) {
                    tarif += 10000;
                }
            } else if (umur < 7) {
                tarif = 40000;
                if (umur >= 4 && tinggi > 120) {
                    tarif += 15000;
                }
            } else { // umur antara 7 - 9 tahun
                tarif = 50000;
                if (umur >= 8 && tinggi > 150) {
                    tarif += 20000;
                }
            }

            System.out.println("Tarif: Rp " + tarif);
        }

        input.close();
    }
}