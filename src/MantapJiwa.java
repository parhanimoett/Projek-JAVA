public class MantapJiwa {
    public static void main(String[] args) {
        int a [] = {5, 6, 9, 2, 1, 120000, -1000, 0};
        int jml_index = a.length;

        System.out.println("-------------------------");

        System.out.print("deret nilai : ");
        int max = a[0], min = a[0];

        for (int i = 0; i < jml_index; i++) {
            System.out.print(a[i] + " ");
            if (a[i] > max){
                max = a[i];
            }
            if (a[i] < min){
                min = a[i];
            }
            
            
        }
        System.out.println();
        System.out.println("min  : " + min);
        System.out.println("maks : " + max);
        System.out.println("-------------------------");



    }

}
