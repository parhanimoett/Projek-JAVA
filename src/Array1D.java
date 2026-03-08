public class Array1D {
    public static void main(String[] args) {
        // Membuat array 1 dimensi berisi nama-nama siswa
        String[] nama = {"Rina", "Budi", "Sari", "Andi", "Lina"};

        // Menampilkan semua nama menggunakan perulangan for
        System.out.println("Daftar Nama Siswa:");
        for (int i = 0; i < nama.length; i++) {
            System.out.println("Siswa ke-" + (i + 1) + ": " + nama[i]);
        }
    }
}
