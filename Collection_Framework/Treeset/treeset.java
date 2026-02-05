import java.util.TreeSet;

public class treeset{
   public static void main(String []args){
    TreeSet<String> t = new TreeSet<>();
    t.add("Samarth");
    t.add("Avadhut");
    t.add("Bhalekar");
    t.add("Kshitija");
    t.add("Zebra");
    t.add("Samarth");
    t.add("Avadhut");

    System.out.println(t);
    t.remove("Zebra");
    System.err.println(t);
    int cnt=0;
    for(String Name:t)
      {
        System.out.println(Name);
        cnt++;
      }
      System.out.println("Count is an :"+cnt);
   } 
}