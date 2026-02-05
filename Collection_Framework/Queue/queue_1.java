import java.util.LinkedList;
import java.util.Queue;

public class queue_1 {
	public static void main(String[] args) {
        Queue<String> q1 = new LinkedList<String>();
        q1.add("Sneha");
        q1.add("Samarth");
        q1.add("Sarthak");
        q1.add("Swaroop");
        q1.add("Sarita");

        System.out.println(q1);
        q1.remove();
        System.err.println(q1);
        System.out.println(q1.size());
        for(String name : q1)
        {
            System.out.println(name);
        }

    }
}