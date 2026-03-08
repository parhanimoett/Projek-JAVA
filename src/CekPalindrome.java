import java.util.Scanner;

public class CekPalindrome {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan kata atau kalimat: ");
            String teks = input.nextLine();

            // Ubah ke huruf kecil & hilangkan spasi dan tanda baca
            String bersih = teks.toLowerCase().replaceAll("[^a-z0-9]", "");

            // Balikkan teks bersih
            String terbalik = new StringBuilder(bersih).reverse().toString();

            System.out.println("\nTeks asli        : " + teks);
            System.out.println("Teks dibersihkan : " + bersih);
            System.out.println("Teks terbalik    : " + terbalik);

            // Bandingkan
            if (bersih.equals(terbalik)) {
                System.out.println("\n✅ \"" + teks + "\" adalah palindrome!");
            } else {
                System.out.println("\n❌ \"" + teks + "\" bukan palindrome.");
            }
        }
    }
}
