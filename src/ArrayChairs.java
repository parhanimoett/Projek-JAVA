public class ArrayChairs {
    public static void main(String[] args) {
        char chairs [][] = {
            {'L','P','L','L','L','P',',',',',' '},
            {'P','L','L','L','L','P','P','P'},
            {'L','P','L','L','L','P','L','P'},
            {'L','P','L','L','L','P','L','L'},
            {'L','P','L','L','L','P','L','P'}
        };
        int pjgData = chairs.length;
        System.out.println("Panjang data :" + pjgData);
        //Panjnag data = ?? =>
        int totalP = 0;
        int totalL = 0;
        int totalK = 0;

        for (int i = 0; i < chairs.length; i++) {
            for (int j = 0; j < chairs[i].length; j++) {
                if (chairs [i][j]=='L'){
                    totalL++;
                }else if (chairs[i][j]=='P')
                    totalP++;
                else {
                    totalK++;
                }
            }
            
        }

        System.out.println("jumlah Laki-laki:" + totalL);
        System.out.println("jumlah Perempuan:" + totalP);
        System.out.println("jumlah Kursi Kosong:" + totalL);
        
    }
}
