public class HillCipher {
    int a, b, c, d;
    String dictionary = "ABCDEFGHIJKLMNOPQRSTUVWXYZ ";

    HillCipher(int a, int b, int c, int d){
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    // determinan HARUS = 1
    public boolean isDeterminan(){
        return ((a * d) - (b * c)) == 1;
    }

    // invers matriks karena det = 1
    public void inversmatriks(){
        int aLama = a;
        int bLama = b;
        int cLama = c;
        int dLama = d;

        a = dLama % 27;
        b = (27 - bLama) % 27;
        c = (27 - cLama) % 27;
        d = aLama % 27;
    }

    public String addSpace(String words){
        return words.length() % 2 == 1 ? words + " " : words;
    }

    public int[] word2Array(String words){
        int[] result = new int[words.length()];
        for(int i = 0; i < words.length(); i++){
            for(int j = 0; j < dictionary.length(); j++){
                if(words.charAt(i) == dictionary.charAt(j)){
                    result[i] = j;
                    break;
                }
            }
        }
        return result;
    }

    public String array2Word(int[] array){
        String result = "";
        for(int i = 0; i < array.length; i++){
            result += dictionary.charAt(array[i]);
        }
        return result;
    }
}
