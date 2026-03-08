public class Sesi10_2 {
    public static void main(String[] args) {
        Sesi10_1 antri1 = new Sesi10_1(5);
        antri1.insert("A");
        antri1.insert("B");
        antri1.insert("C");
        antri1.insert("D");
        

        antri1.info();

        System.out.println(antri1.infoPalingDepan());
        System.out.println(antri1.infoPalingBelakang());

        System.out.println("----------------------------");
        antri1.remove();
        antri1.info();

        System.out.println(antri1.infoPalingDepan());
        System.out.println(antri1.infoPalingBelakang());
    }

}
