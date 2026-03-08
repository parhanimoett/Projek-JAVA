public class ArrayCouple {
    public static void main(String[] args) {
        // Membuat array bertipe char berisi data jenis kelamin penonton
        // 'L' = Laki-laki, 'P' = Perempuan
        char[] kursi = {'L', 'P', 'L', 'L', 'P', 'L', 'L', 'P'};

        // Variabel untuk menghitung jumlah pasangan penonton
        int pasangan = 0;

        // Melakukan perulangan untuk mengecek kursi yang bersebelahan
        for (int i = 0; i < kursi.length - 1; i++) {
            // Jika ditemukan pasangan L dan P atau P dan L yang duduk bersebelahan
            if ((kursi[i] == 'L' && kursi[i + 1] == 'P') || 
                (kursi[i] == 'P' && kursi[i + 1] == 'L')) {
                // Tambahkan jumlah pasangan
                pasangan++;
            }
        }
        
        // Menampilkan jumlah pasangan penonton yang ditemukan
        System.out.println("Jumlah pasangan penonton: " + pasangan);
    }
}
