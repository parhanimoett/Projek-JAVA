public class MatriksIdentitas {
    public static void main(String[] args) {
        // Menentukan jumlah baris dan kolom matriks (10x10)
        int baris = 10;
        int kolom = 10;

        // Membuat array 2 dimensi dengan ukuran baris x kolom
        int matriks[][] = new int[baris][kolom];

        // Perulangan untuk mengisi nilai setiap elemen matriks
        for (int brs = 0; brs < matriks.length; brs++) {              // Loop untuk baris
            for (int klm = 0; klm < matriks[brs].length; klm++) {     // Loop untuk kolom
                // Jika posisi baris dan kolom sama, isi dengan angka 1
                if (brs == klm) {
                    matriks[brs][klm] = 1;
                }
                // Jika posisi baris dan kolom berbeda, isi dengan angka 0
                else {
                    matriks[brs][klm] = 0;
                }
                // Menampilkan hasil isi matriks
                System.out.print(matriks[brs][klm] + " ");
            }
            // Pindah ke baris baru setelah satu baris selesai ditampilkan
            System.out.println();
        }
    }
}
