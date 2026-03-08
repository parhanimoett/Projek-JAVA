public class Sesi12_3 {
    public static void main(String[] args) {
        int[] angka = {7, 2, 5, 9, 0, 1, 6};

        for (int i = 1; i < angka.length; i++) {
            int key = angka[i];     // angka yang mau disisipin
            int j = i - 1;

            // geser ke kanan selama lebih besar dari key
            while (j >= 0 && angka[j] > key) {
                angka[j + 1] = angka[j];
                j--;
            }

            // sisipin key
            angka[j + 1] = key;

            // cetak kondisi array
            for (int k = 0; k < angka.length; k++) {
                System.out.print(angka[k] + " ");
            }
            System.out.println();
        }
    }
}
