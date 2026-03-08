import java.util.Scanner;

public class OperasiAritmatika {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input bilangan
        System.out.print("Input bilangan 1 : ");
        int bil1 = input.nextInt();

        System.out.print("Input bilangan 2 : ");
        int bil2 = input.nextInt();

        System.out.print("Input Operator (+, -, *, /, %) : ");
        char operator = input.next().charAt(0);

        double hasil; // pakai double untuk menangani pembagian
        switch (operator) {
            case '+':
                hasil = bil1 + bil2;
                System.out.println("Hasil penjumlahan " + bil1 + " dan " + bil2 + " adalah " + hasil);
                break;
            case '-':
                hasil = bil1 - bil2;
                System.out.println("Hasil pengurangan " + bil1 + " dan " + bil2 + " adalah " + hasil);
                break;
            case '*':
                hasil = bil1 * bil2;
                System.out.println("Hasil perkalian " + bil1 + " dan " + bil2 + " adalah " + hasil);
                break;
            case '/':
                if (bil2 != 0) {
                    hasil = (double) bil1 / bil2;
                    System.out.println("Hasil pembagian " + bil1 + " dan " + bil2 + " adalah " + hasil);
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
                }
                break;
            case '%':
                if (bil2 != 0) {
                    hasil = bil1 % bil2;
                    System.out.println("Hasil modulus " + bil1 + " dan " + bil2 + " adalah " + hasil);
                } else {
                    System.out.println("Error: Modulus dengan nol tidak diperbolehkan.");
                }
                break;
            default:
                System.out.println("Operator tidak dikenali. Gunakan +, -, *, /, atau %");
        }

        input.close();
    }
}
