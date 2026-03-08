public class BinarySearch {

    public void urutkan(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    public int cari(int[] data, int target) {
        int kiri = 0;
        int kanan = data.length - 1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;

            if (data[tengah] == target) {
                return tengah;
            } else if (data[tengah] < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }
}
