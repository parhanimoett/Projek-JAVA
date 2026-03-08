public class StackList {
    public static void main(String[] args) {
        Stack mybook = new Stack ();
        mybook.push("1");
        mybook.push("2");
        mybook.push("3");
        mybook.push("4");
        mybook.push("5");
        mybook.push("6");
        mybook.push("7");
        mybook.push("8");
        mybook.push("9");
        mybook.push("10");
        mybook.infoStack();
        System.out.println("-----------------------------------------------");

        System.out.println("Data yang di pop adl : " + mybook.pop());
        mybook.infoStack();

        System.out.println("--------------------------------------");

        mybook.push("98");
        mybook.infoStack();
        
        
    }

}
