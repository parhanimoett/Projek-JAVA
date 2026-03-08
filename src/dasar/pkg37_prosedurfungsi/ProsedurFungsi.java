package dasar.pkg37_prosedurfungsi;

public class ProsedurFungsi {

    //Prosedur
        public static void siswa (){
            String nama = "Moch. Parhan";
            int umur = 18;
            System.out.println(nama + " - " + umur + " th");
    }

    //Fungsi
        public static String siswi (){
            String nama = "Sari Nurbanyanti";
            int umur = 18;
            return nama + " - " + umur + " th";
        }

    public static void main(String[] args) {
        siswa();
        System.out.println(siswi ());
    }

}
