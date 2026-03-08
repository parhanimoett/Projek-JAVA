public class CountVokal {
    public static void main(String[] args) {
        // A, I, U, E, O
        //A = ?, I = ?, dst...

        String kalimat = "Hallo apa Kabar Kamu";
        int panjang = kalimat .length();
        int totalA = 0;
        int totalI = 0;
        int totalU = 0;
        int totalE = 0;
        int totalO = 0;
        int totalVokal = 0;
        int totalKonsonan = 0;
        for(int i=0; i < panjang; i++){
            char huruf = kalimat.charAt(i);
            if(huruf=='a'){
                totalA = totalA + 1;
            }
            else if(huruf=='i'){
                totalI = totalI + 1;
            }
            else if(huruf=='u'){
                totalU = totalU + 1;
            }
            else if(huruf=='e'){
                totalE = totalE + 1;
            }
            else if(huruf=='o'){
                totalO = totalO + 1;
            }
        }
        totalVokal = totalA + totalI + totalU + totalE + totalO;
        totalKonsonan = panjang - totalVokal;

        System.out.println("Jumlah huruf A :" + totalA);
        System.out.println("Jumlah huruf I :" + totalI);
        System.out.println("Jumlah huruf U :" + totalU);
        System.out.println("Jumlah huruf E :" + totalE);
        System.out.println("Jumlah huruf O :" + totalO);
        System.out.println("Jumlah huruf Vokal :" + totalVokal);
        System.out.println("Jumlah huruf KonsonaN :" + totalKonsonan);
    }
}
