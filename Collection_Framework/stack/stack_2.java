import java.util.Stack;

public class stack_2 {
    public static void main(String[] args) {
        Stack<String> A1 = new Stack<>();
        A1.push("Samarth");
        A1.push("Sneha");
        A1.push("Sarthak");
        A1.push("Swaroop");
        A1.push("Shlok");
        A1.push("Sayaji");
        System.out.println(A1);
        A1.pop();
        System.err.println(A1);
        System.out.println(A1.size());
        int cnt = 0;
        for(int i=0;i<A1.size();i++)
        {
            cnt++;
            System.out.println(A1.get(i));
        }
      System.err.println("Count is:"+cnt);
    }
}
