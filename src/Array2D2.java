public class Array2D2 {
    public static void main(String[] args) {
        // Membuat array 2 dimensi berukuran 2x3
        int[][] angka = {
            {10, 20, 30},
            {40, 50, 60}
        };

        // Menampilkan isi array menggunakan nested loop
        System.out.println("Isi Array 2 Dimensi:");
        for (int i = 0; i < angka.length; i++) {         // Loop baris
            for (int j = 0; j < angka[i].length; j++) {  // Loop kolom
                System.out.print(angka[i][j] + " ");     // Menampilkan nilai
            }
            System.out.println(); // Pindah baris setelah satu baris selesai
        }
    }
}
