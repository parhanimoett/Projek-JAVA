public class Array2D {
    public static void main(String[] args) {
        // Membuat array 2 dimensi berukuran 2x2 (2 baris dan 2 kolom)
        int data[][] = new int[2][2];

        // Memberikan nilai pada setiap elemen array 2D
        data[0][0] = 5;   // Baris 0, Kolom 0
        data[0][1] = 7;   // Baris 0, Kolom 1
        data[1][0] = 9;   // Baris 1, Kolom 0
        data[1][1] = 10;  // Baris 1, Kolom 1

        // Menampilkan nilai setiap elemen array
        System.out.println("Nilai baris ke 0, kolom 0: " + data[0][0]);
        System.out.println("Nilai baris ke 0, kolom 1: " + data[0][1]);
        System.out.println("Nilai baris ke 1, kolom 0: " + data[1][0]);
        System.out.println("Nilai baris ke 1, kolom 1: " + data[1][1]);
        
        // Variabel untuk menampung jumlah total nilai dari seluruh elemen array
        int total = 0;

        // Menggunakan nested loop (for di dalam for) untuk menelusuri seluruh elemen array
        for (int i = 0; i < data.length; i++) {        // Perulangan baris
            for (int j = 0; j < data[i].length; j++) { // Perulangan kolom
                System.out.println(i + "," + j);       // Menampilkan posisi indeks elemen
                total = total + data[i][j];            // Menjumlahkan nilai elemen ke variabel total
                System.out.println(data[i][j]);        // Menampilkan nilai elemen
            }
        }

        // Menampilkan hasil total penjumlahan semua elemen array
        System.out.println("Jumlah Total data: " + total);
    }
}
