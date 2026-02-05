import java.util.LinkedList;
import java.util.Collections;

public class collection_1{
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(45);
        list.add(488);
        list.add(10);
        list.add(20);
        list.add(50);
        list.add(35);
        list.addFirst(5);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        System.out.println(Collections.min(list));
    }
}