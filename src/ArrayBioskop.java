public class ArrayBioskop {
    public static void main(String[] args) {
        // Membuat array 1 dimensi bertipe char untuk mewakili penonton di kursi bioskop
        // 'L' = Laki-laki, 'P' = Perempuan, dan karakter lain bisa dianggap kursi kosong
        char[] kursi = {'L', 'P', 'L', 'L', 'P', 'L', 'L', 'P'};

        // Permasalahan yang ingin diselesaikan:
        // 1. Menghitung jumlah penonton laki-laki dan perempuan
        // 2. Menghitung jumlah kursi kosong
        // 3. Menghitung total pendapatan (harga tiket = 35.000)

        // Inisialisasi variabel
        int jumlahL = 0;       // Menyimpan jumlah penonton laki-laki
        int jumlahP = 0;       // Menyimpan jumlah penonton perempuan
        int kursiKosong = 0;   // Menyimpan jumlah kursi kosong
        int hargaTiket = 35000; // Harga tiket per orang

        // Perulangan untuk menghitung jumlah L, P, dan kursi kosong
        for (int i = 0; i < kursi.length; i++) {
            if (kursi[i] == 'L' || kursi[i] == 'l') {   // Jika huruf 'L' atau 'l'
                jumlahL++;
            } 
            else if (kursi[i] == 'P' || kursi[i] == 'p') { // Jika huruf 'P' atau 'p'
                jumlahP++;
            } 
            else { // Jika bukan L atau P berarti kursi kosong
                kursiKosong++;
            }
        }

        // Menghitung total penonton dan pendapatan
        int totalPenonton = jumlahL + jumlahP;
        int totalPendapatan = totalPenonton * hargaTiket;

        // Menampilkan hasil akhir ke layar
        System.out.println("=== HASIL DATA PENONTON BIOSKOP ===");
        System.out.println("Jumlah Penonton Laki-laki  : " + jumlahL);
        System.out.println("Jumlah Penonton Perempuan  : " + jumlahP);
        System.out.println("Jumlah Kursi Kosong        : " + kursiKosong);
        System.out.println("Total Penonton             : " + totalPenonton);
        System.out.println("Total Pendapatan           : Rp " + totalPendapatan);
    }
}
