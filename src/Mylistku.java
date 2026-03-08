
import java.util.ArrayList;

public class Mylistku {
    public static void main(String[] args) {
        ArrayList <String> datamahasiswa = new ArrayList<>();
        datamahasiswa.add("Andi");
        datamahasiswa.add("Budi");
        datamahasiswa.add("Cika");

        System.out.println("----- Daftar Mahasiswa TI25E -----");
        for (int i = 0; i < datamahasiswa.size(); i++) {
            System.out.println((i + 1) + ". " + datamahasiswa.get(i));
        }

        datamahasiswa.remove(0);

        System.out.println("----- Data Baru Mahasiswa TI25E -----");
        int no = 1;
        for (String newdatamahasiswa : datamahasiswa) {
            System.out.println(no + ". " + newdatamahasiswa);
            no++;
        }
    }

}
