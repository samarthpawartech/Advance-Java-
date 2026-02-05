import java.util.ArrayList;

class Arraylst
{
    public static void main(String[] args) {
        ArrayList<String> a1= new ArrayList<>();
        a1.add("Samarth");
        a1.add("Dhanaji");
        a1.add("Pawar");
        a1.add("Sarita");
        a1.add("Samarth");

        System.out.println(a1);
          a1.remove(1);
          System.out.println(a1);

    }
}