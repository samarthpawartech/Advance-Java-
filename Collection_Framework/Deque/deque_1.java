import java.util.ArrayDeque;
import java.util.Deque;

public class deque_1 {
    public static void main(String[] args) {
Deque<String> dq = new ArrayDeque<>();
dq.add("Samarth");
dq.add("Dhanaji");
dq.add("Pawar");
dq.addFirst("Don");

System.out.println(dq);
dq.removeLast();
System.err.println(dq);
int cnt = 0;
for (String element : dq) {
    System.out.println(element);
    cnt++;
}
System.out.println("count is:"+cnt);
  }
}
