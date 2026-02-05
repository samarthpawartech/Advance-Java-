import java.util.ArrayList;

class Studentdata{
    String name;
    int roll;
    Studentdata(String name,int roll)
    {
            this.name= name;
            this.roll= roll;

    }
    String display()
    {
        return "Name:" + name + ", Roll Number:" + roll;
    }
}
public class collections_2{
    public static void main(String[] args) {
        ArrayList<Studentdata> S1 = new ArrayList<>();
        S1.add(new Studentdata("Samarth",502));
        S1.add(new Studentdata("Sneha",504));
        S1.add(new Studentdata("Sarthak",503));

        System.out.println("Student List:");
       for(Studentdata s : S1) {
           System.out.println(s.display());
       }
    }
}