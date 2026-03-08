public class MieAyam {
    public static void main(String[] args) {
    int a [] = {5, 4,9,8,2,1,100,500,-9,4};
    int jml_index = a.length;

    System.out.print("deret angka : ");
    
    int max = a[0], min = a[0];
        for (int i = 0; i < jml_index; i++) {
            System.out.print(a[i] + " ");
            if(a[i] > max){
                max = a[i];
            }
            if(a[i] < min){
                min = a[i];
            }
        }
        System.out.println();

        System.out.println("nilai max : "+ max);
        System.out.println("nilai min : "+ min);
        
    }

}
