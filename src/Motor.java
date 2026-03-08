public class Motor {
    
    // Atribut atau variabel
    String warna;
    int kecepatan;
    String merk;
    boolean isOn;

    /**
     * Method dibagi 2
     * 1. Setter -> memberi nilai ke atribut (void)
     * 2. Getter -> mengambil nilai atribut (tipe data)
     */

     public void setMotor(String w, int v, String merk){
        warna = w;
        kecepatan = v;
        this.merk = merk;
     }

     public String getWarna(){
        return warna;
     }

     public int getKecepatan(){
        return kecepatan;
     }

     public String getMerk(){
        return merk;
     }

     public void setOn(){
        if(isOn)
        isOn = true;
     }

     public void setOff(){
        isOn = false;
     }
     
     public void setKecepatan(int v){
        kecepatan += v;
     }

     public void infoMotor(){
        System.out.println("Merk : " + getMerk());
        System.out.println("Warna : " + getWarna());
        System.out.println("Kecepatan : " + getKecepatan() + "Km/h");
     }
}
