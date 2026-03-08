package dasar.pkg1_tipedata_escapesquences;

public class TipeData {
    public static void main(String[] args) {
       /*
       Tipe Data

       Angka
         integer        -> int -> bilangan bulat -> bilangan yang tidak ada komanya
         floating point -> float -> bilangan berkoma
         double         -> double -> bilangan berkoma -> memiliki kapasitas digit yang lebih banyak dari float
       Text
        string -> kata / kalimay (Saya sedang makan)
        char   -> karakter (A) (B) (-) (+)
       Boolean
        bool -> true/false
      */
        //Variabel
        //tipe data nama_variabel = isi_variabel
        //tipe data nama_variabel;
        // Deklarasi : mewujudkan yang awalnya ga ada kita adakan di program ini
        

       int umur = 20;
       System.out.println("Umur = " + umur + " tahun");

       float berat = (float) 78.9;
       System.out.println("Berat badan saya = " + berat + " kg");

       double tinggi = 170.9999999999;
       System.out.println("Tinggi saya = " + tinggi + " cm");

       //String
       String nama = "Moch. Parhan";
       System.out.println("nama saya : " + nama);

       char Gender = 'L';
       System.out.println("insial saya : " + Gender);

       //Boolean
       boolean sehat = true;
       System.out.println("Sehat : " + sehat);

      System.out.println("                     ");


       //Lebih dalam

       String identitas = "Kaizoo";
       int usia = 18;
       double BB = 64.5;

       /*
       \t -> tab
       \n -> enter
       \b -> backspace
      */

       System.out.println("Nama saya \t\t: " + identitas + "\nUsia saya \t\t: " + usia + " tahun");
       System.out.println("BB saya \t\t: " + BB);


    }
}
