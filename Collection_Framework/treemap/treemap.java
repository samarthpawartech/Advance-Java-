import java.util.TreeMap;

public class treemap{
public static void main(String[] args) {
    TreeMap<String,Integer> tMap = new TreeMap<>();
    tMap.put("Samarth", 9322);
    tMap.put("Samadhan", 6666);
    tMap.put("Viraj", 662006);
    tMap.put("kaka Mane", 9588);
    tMap.put("Vishal", 9822);
    System.out.println(tMap);
    tMap.remove("Samarth");
    System.err.println(tMap);
for(String i : tMap.keySet()) 
{
    System.out.println(i + " : " + tMap.get(i));
}
}  
}  