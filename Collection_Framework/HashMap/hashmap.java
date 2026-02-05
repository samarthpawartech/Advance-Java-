import java.util.HashMap;

public class hashmap
{
    public static void main(String[] args)
  {
    HashMap<String, Integer> H = new HashMap<>(); 
    H.put("Samarth", 9322);
    H.put("Dhanaji ", 9890);
    H.put("Sneha", 9373);
    H.put("Dipali ", 44971);

    System.out.println(H);
    H.remove("Samarth"); 
    System.err.println(H);
    for(String i : H.keySet()) {
        System.out.println(i + " : " + H.get(i));
    }
    System.out.println("Program Done:");
    
  }
}