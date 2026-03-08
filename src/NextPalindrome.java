import java.util.Scanner;

public class NextPalindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int num = input.nextInt();

        int next = findNextPalindrome(num);
        System.out.println("Palindrome berikutnya: " + next);
    }

    // Fungsinya untuk mencari palindrome berikutnya
    public static int findNextPalindrome(int num) {
        for (int i = num + 1; ; i++) {
            if (isPalindrome(i)) {
                return i;
            }
        }
    }

    // Fungsinya untuk mengecek apakah angka palindrome
    public static boolean isPalindrome(int n) {
        String s = Integer.toString(n);
        String rev = new StringBuilder(s).reverse().toString();
        return s.equals(rev);
    }
}
