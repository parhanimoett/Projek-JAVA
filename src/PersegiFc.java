import java.util.Scanner;

public class PersegiFc {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            System.out.print("Masukkan nomor punggung pemain: ");
            int nomor = input.nextInt();

            System.out.println("Nomor punggung: " + nomor);
            System.out.println("Posisi yang mungkin: ");

            // Kondisi untuk nomor genap
            if (nomor % 2 == 0) {
                System.out.println("- Target Attacker");
                if (nomor >= 50 && nomor <= 100) {
                    System.out.println("- Berhak dipilih menjadi Captain Team");
                }
            }

            // Kondisi untuk nomor ganjil
            if (nomor % 2 != 0) {
                if (nomor > 90) {
                    System.out.println("- Playmaker");
                } else {
                    System.out.println("- Defender");
                }
            }

            // Kondisi tambahan untuk kelipatan 3 dan 5
            if (nomor % 3 == 0 && nomor % 5 == 0) {
                System.out.println("- Keeper");
            }
        }
    }
}
