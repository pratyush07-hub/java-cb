import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Array_List_Demo {
    public static void main(String[] args) {
        ArrayList<Integer> ll = new ArrayList<>();
        System.out.println(ll);

        ll.add(10);  // complexity O(1)
        ll.add(20);
        ll.add(30);
        ll.add(40);

        ll.add(2, 50);  // complexity O(n)
        System.out.println(ll);
        System.out.println(ll.get(3));

        System.out.println(ll.remove(2));
        System.out.println(ll);

        // to update value at particular index
        ll.set(2, 7);
        System.out.println(ll);
        System.out.println(ll.size());

        Collections.sort(ll);  // O(n(logn))
        System.out.println(ll);
    }
}
