import java.util.Scanner;

public class SeleksiProgrammer {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {

            // Menampilkan sistem penilaian
            System.out.println("=== Sistem Penilaian Calon Programmer ===");
            System.out.println("Nilai Coding:");
            System.out.println("- > 80  : LOLOS");
            System.out.println("- 60 - 80 : DIPERTIMBANGKAN");
            System.out.println("- < 60  : GAGAL\n");
            System.out.println("Nilai Interview:");
            System.out.println("- A atau B : LOLOS");
            System.out.println("- C atau D : GAGAL");
            System.out.println("---------------------------------------\n");

            // Input nilai coding
            System.out.print("Masukkan nilai coding (0 - 100): ");
            int nilaiCoding = input.nextInt();

            // Input nilai interview
            System.out.print("Masukkan nilai interview (A / B / C / D): ");
            String nilaiInterview = input.next();

            // Menentukan hasil tes coding
            String hasilCoding;
            if (nilaiCoding > 80) {
                hasilCoding = "LOLOS";
            } else if (nilaiCoding >= 60) {  
                hasilCoding = "DIPERTIMBANGKAN";
            } else {
                hasilCoding = "GAGAL";
            }

            // Menentukan hasil tes interview
            String hasilInterview;
            if ("A".equalsIgnoreCase(nilaiInterview) || "B".equalsIgnoreCase(nilaiInterview)) {
                hasilInterview = "LOLOS";
            } else {
                hasilInterview = "GAGAL";
            }

            // Menampilkan hasil masing-masing tes
            System.out.println("\nHasil Tes Coding   : " + hasilCoding);
            System.out.println("Hasil Tes Interview: " + hasilInterview);

            // Menentukan hasil akhir
            if ((hasilCoding.equals("LOLOS") || hasilCoding.equals("DIPERTIMBANGKAN")) 
                 && hasilInterview.equals("LOLOS")) {
                System.out.println("\nSelamat Kamu Berhasil Menjadi Calon Programmer!");
            } else {
                System.out.println("\nMaaf Kamu Belum Berhasil Menjadi Calon Programmer.");
            }
        }
    }
}
