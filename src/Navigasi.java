import java.util.Scanner;

public class Navigasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StackBrowser browser = new StackBrowser();
        String menu;

        while (true) {
            System.out.println("Pilih Menu:");
            System.out.println("1. Input URL");
            System.out.println("2. Maju (Forward)");
            System.out.println("3. Kembali (Back)");
            System.out.println("4. Keluar");
            System.out.print("Menu: ");

            menu = input.nextLine();

            switch (menu) {
                case "1":
                    System.out.print("Input URL: ");
                    String url = input.nextLine();
                    browser.bukaHalaman(url);
                    break;

                case "2":
                    browser.maju();
                    break;

                case "3":
                    browser.kembali();
                    break;

                case "4":
                    System.out.println("Keluar dari program.");
                    input.close();
                    System.exit(0);

                default:
                    System.out.println("Menu tidak valid, pilih 1-4.");
            }
        }
    }
}