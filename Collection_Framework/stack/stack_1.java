import java.util.Stack;

public class stack_1 {
public static void main(String[] args) {
    Stack<Integer> s = new Stack<>();
    s.push(5);
    s.push(4);
    s.push(3);
    s.push(2);
    s.push(1);
    s.push(0);
    System.out.println(s);
    s.pop();
    s.pop();
    System.err.println(s.pop());
    System.out.println(s.peek());
    System.out.println(s);
}
}