import java.util.ArrayList;

public class ArrayList2 {
    public static void main(String[] args) {
        ArrayList<Integer> A1 = new ArrayList<>();
        A1.add(15);
        A1.add(85);
        A1.add(95);
        A1.add(15);
        A1.add(05);
        A1.add(95);
        A1.add(55);
        A1.add(52);
        A1.add(53);

        System.out.println(A1.size());
        int a=0;
        int c=0;

        for(int i=0;i<A1.size(); i++)
        {
            if(A1.get(i)<18)
            {
                c++;
            }
            else if(A1.get(i)>18)
            {
                a++;
            }
            
        }
        System.out.println("Childs:"+c);
        System.out.println("Adults:"+a);
    }
    
}
