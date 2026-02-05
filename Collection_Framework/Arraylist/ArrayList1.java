import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<String> a1 = new ArrayList<>();
        a1.add("Asa");
        a1.add("ASsa");
        a1.add("Ara");
        a1.add("Aqa");
        a1.add("Aaa");
        a1.add("As");

        System.out.println(a1); 
        System.out.println(a1.size());
         for(int i=0;i<a1.size(); i++)
        {
        System.out.println(a1.get(i));
        }
        
    }
}
 