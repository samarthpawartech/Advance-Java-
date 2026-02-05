import java.util.LinkedList;
 class MyLinkedList {
public static void main(String[] args) {
    LinkedList<String> list = new LinkedList<String>();
    list.addFirst("ss");
    list.addLast("aa");
    list.add("ab");
    list.add("sh");

    System.out.println(list);

    System.out.println(getlast(list));
}

public static String getlast(LinkedList<String> list) {
    return list.getLast();
}
}