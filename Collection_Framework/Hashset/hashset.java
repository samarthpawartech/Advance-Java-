import java.util.HashSet;

public class hashset{
    public static void main(String []args){
        HashSet<String> h1 = new HashSet<>();
        h1.add("Samarth");
        h1.add("Samarth");
        h1.add("Sneha");
        h1.add("Swaroop");
        h1.add("Sarthak");

        System.out.println(h1);
        h1.remove("Sneha"); 
        System.err.println(h1);
        int cnt=0;
    for ( String element : h1)
    {
         System.out.println(element);
         cnt++;
    }
        System.out.println("count is:"+cnt);
    }
}