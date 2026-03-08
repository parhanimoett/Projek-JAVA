public class Stack {
    final int max_data = 10;

    String tumpukan [] = new String [max_data];

    int teratas;

    public Stack(){
        teratas = 0;
    }

    public void push (String data){
        if(teratas == max_data){
            System.out.println("Tumpukan sudah penuh");
        }else{
            teratas++;
            tumpukan[max_data - teratas] = data;
        }  
    }

    public boolean empty(){
        return teratas == 0;
    }

    public String pop(){
        String data = null;
        if(!empty()){
            for (int i = 0; i < tumpukan.length; i++) {
            if(tumpukan[i] != null){
                data = tumpukan[i];
                tumpukan[i] = null;
                break;
            }
            
        }
            teratas--;
            return data;
        }
            else{
                return "Tumpukan sudah kosong";
            } 
    }

    public void infoStack(){
        for (int i = 0; i < tumpukan.length; i++) {
            System.out.println((i + 1) + ". " + tumpukan[i]);
        }
    }

}
