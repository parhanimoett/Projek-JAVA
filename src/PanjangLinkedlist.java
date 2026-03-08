import java.util.LinkedList;
import java.util.Scanner;

public class PanjangLinkedlist {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LinkedList<Integer> list1 = new LinkedList<>();
        LinkedList<Integer> list2 = new LinkedList<>();
        LinkedList<Integer> list3 = new LinkedList<>();

        // Input Linked List 1
        System.out.print("Masukkan jumlah data Linked List 1: ");
        int n1 = input.nextInt();
        for (int i = 0; i < n1; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            list1.add(input.nextInt());
        }

        System.out.println(" ");

        // Input Linked List 2
        System.out.print("Masukkan jumlah data Linked List 2: ");
        int n2 = input.nextInt();
        for (int i = 0; i < n2; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            list2.add(input.nextInt());
        }

        System.out.println(" ");

        // Input Linked List 3
        System.out.print("Masukkan jumlah data Linked List 3: ");
        int n3 = input.nextInt();
        for (int i = 0; i < n3; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            list3.add(input.nextInt());
        }

        int len1 = list1.size();
        int len2 = list2.size();
        int len3 = list3.size();

        System.out.println(" ");
        System.out.println("=== HASIL ===");

        // Perbandingan panjang Linked List
        if (len1 == len2 && len2 == len3) {
            System.out.println("Semua Linked List memiliki panjang yang sama");
            System.out.println("List 1: " + list1);
            System.out.println("List 2: " + list2);
            System.out.println("List 3: " + list3);
        } else {
            System.out.println("Linked List dengan panjang paling besar");

            if (len1 >= len2 && len1 >= len3) {
                System.out.println("List 1: " + list1);
            } else if (len2 >= len1 && len2 >= len3) {
                System.out.println("List 2: " + list2);
            } else {
                System.out.println("List 3: " + list3);
            }
        }

        input.close();
    }
}
