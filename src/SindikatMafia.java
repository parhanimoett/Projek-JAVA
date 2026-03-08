import java.util.Scanner;

public class SindikatMafia {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) { 

            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();
            input.nextLine(); // membersihkan newline

            System.out.print("Masukkan tempat tinggal: ");
            String tempat = input.nextLine();

            System.out.print("Masukkan jumlah tabungan ($): ");
            double tabungan = input.nextDouble();

            // Logika deteksi mafia
            if (umur > 40
                    && (tempat.equalsIgnoreCase("Nevada")
                    || tempat.equalsIgnoreCase("New York")
                    || tempat.equalsIgnoreCase("Havana"))
                    && tabungan > 10000000) {
                System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan pangkat Don.");
            } else if (umur >= 25 && umur <= 40
                    && (tempat.equalsIgnoreCase("New Jersey")
                    || tempat.equalsIgnoreCase("Manhattan")
                    || tempat.equalsIgnoreCase("Nevada"))
                    && tabungan >= 1000000 && tabungan <= 2000000) {
                System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan pangkat Underboss.");
            } else if (umur >= 18 && umur <= 24
                    && (tempat.equalsIgnoreCase("California")
                    || tempat.equalsIgnoreCase("Detroit")
                    || tempat.equalsIgnoreCase("Boston"))
                    && tabungan < 1000000) {
                System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan pangkat Capo.");
            } else {
                System.out.println(nama + " tidak mencurigakan.");
            }
        }
    }
}
