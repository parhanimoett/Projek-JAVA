public class Cari_Data {
    public static void main(String[] args) {

        int[] data = {10, 70, 5, 80, 90, 25};
        int angkaDicari = 25;

        BinarySearch bs = new BinarySearch();

        bs.urutkan(data);

        int hasil = bs.cari(data, angkaDicari);

        if (hasil != -1) {
            System.out.println("Angka " + angkaDicari + " ditemukan pada index ke-" + hasil);
        } else {
            System.out.println("Angka tidak ditemukan");
        }
    }
}
