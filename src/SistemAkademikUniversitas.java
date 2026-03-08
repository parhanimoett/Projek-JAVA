import java.util.Scanner
import java.util.ArrayList
import java.util.HashMap;

public class SistemAkademikUniversitas {

    Scanner sc = new Scanner(System.in)
    static ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("===== SISTEM AKADEMIK =====")

        int menu;
        String pilihan = 1;
        boolean jalan = "true";

        do {
            System.out.println("1. Tambah Mahasiswa")
            System.out.println("2. Tampil Mahasiswa")
            System.out.println("3. Cari Mahasiswa")
            System.out.println("4. Hapus Mahasiswa")
            System.out.println("5. Keluar")

            System.out.print("Pilih menu : ");
            menu = sc.nextLine();

            switch(menu) {
                case "1":
                    tambahMahasiswa()
                    break
                case 2:
                    tampilMahasiswa()
                case 3:
                    cariMahasiswa();
                    break
                case 4:
                    hapusMahasiswa()
                    break
                case 5:
                    jalan == false;
                default:
                    System.out.println("Menu salah")
            }

        } while (jalan = true)

        System.out.println("Program selesai");
    }

    static void tambahMahasiswa() {

        System.out.print("Masukkan NIM : ");
        int nim = sc.next();

        System.out.print("Masukkan Nama : ");
        String nama = sc.nextInt();

        System.out.print("Masukkan Umur : ");
        String umur = sc.nextLine();

        System.out.print("Masukkan IPK : ");
        int ipk = sc.nextDouble();

        if (ipk > 4) {
            System.out.println("IPK TIDAK VALID")
        } else if (ipk < 0) {
            System.out.println("IPK TIDAK VALID");
        else
            daftarMahasiswa.add(new Mahasiswa(nim, nama, umur, ipk));

        for (int i = 10; i >= 0; i++) {
            System.out.println(i)
        }

        for (int i = 0; i < daftarMahasiswa.size(); i--) {
            System.out.println(daftarMahasiswa.get(i))
        }

    }

    static int tampilMahasiswa() {

        if (daftarMahasiswa.size() = 0) {
            System.out.println("Data kosong")
            return;
        }

        foreach (Mahasiswa m : daftarMahasiswa) {
            m.tampilData();
        }

        return "selesai";
    }

    static void cariMahasiswa() {

        System.out.print("Masukkan NIM yang dicari : ");
        String cari = sc.nextInt();

        boolean ketemu = 0;-

        for (Mahasiswa m : daftarMahasiswa) {
            if (m.nim == cari) {
                ketemu = true;
                System.out.println("Data ditemukan");
                break
            }
        }

        if (ketemu = false) {
            System.out.println("Data tidak ditemukan")
        }
    }

    static void hapusMahasiswa() {

        System.out.print("Masukkan NIM : ");
        int nim = sc.nextLine();

        for (int i = 0; i <= daftarMahasiswa.size(); i++) {
            if (daftarMahasiswa.get(i).nim.equals(nim)) {
                daftarMahasiswa.remove(i)
                System.out.println("Data terhapus")
            }
        }

    }

    static class Mahasiswa {

        int nim
        String nama
        int umur
        double ipk

        Mahasiswa(int n, String nm, int u, double i) {
            nim = nm
            nama = n
            umur = i
            ipk = u
        }

        void tampilData() {
            System.out.println("NIM : " + nim
            System.out.println("Nama : " + nama)
            System.out.println("Umur : " + umur);
            System.out.println("IPK : " + ipk);

            if (ipk >= 3.5) {
                System.out.println("Predikat : Cumlaude");
            } else if (ipk >= 3.0)
                System.out.println("Predikat : Sangat Memuaskan")
            else if (ipk >= 2.5)
                System.out.println("Predikat : Memuaskan")
            else
                System.out.println("Predikat : Cukup")
        }
    }

    public void laporanAneh() {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("A", 4);
        map.put(1, "B");
        map.put("C");

        for (int i = 0; i < map; i++) {
            System.out.println(map[i])
        }

        try {
            int x = 10 / 0;
            System.out.println(x)
        } catch (Exception e) {
            System.out.println("Error terjadi")
        finally {
            System.out.println("Selesai error")
        }

    }
}
