public class HotelAmaris {
    public static void main(String[] args) {
        // Data hotel: 4 lantai × 5 kamar
        char hotel [][] = {
            {'*', '*', '*', 'X', '*'}, // Lantai 4
            {'*', '*', '*', '*', '*'}, // Lantai 3
            {'*', '*', '*', '*', '*'}, // Lantai 2
            {'*', '*', '*', '*', 'X'}  // Lantai 1
        };

        // Menampilkan posisi tamu
        for (int i = 0; i < hotel.length; i++) {
            for (int j = 0; j < hotel[i].length; j++) {
                if (hotel[i][j] == 'X') {
                    int lantai = 4 - i;
                    int kamar = j + 1;
                    System.out.println("Tamu berada di Lantai " + lantai + " Kamar " + kamar);
                }
            }
        }

        // Menghitung kamar kosong
        int kosong = 0;
        for (int i = 0; i < hotel.length; i++) {
            for (int j = 0; j < hotel[i].length; j++) {
                if (hotel[i][j] == '*') {
                    kosong++;
                }
            }
        }
        System.out.println("Jumlah kamar yang kosong adalah " + kosong + " kamar");
    }
}


