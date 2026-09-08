package Iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Listiterator {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Sam");
        names.add("John");
        names.add("Alex");

        ListIterator<String> iterator = names.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("PRevious:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
        System.out.println("MOdify elements");
        while (iterator.hasNext()) {

            String name = iterator.next();

            if (name.equals("John")) {
                iterator.set("Rahul");
            }
        }
        System.out.println(names);
        iterator.add("David");
        System.out.println(names);
        iterator.previous();
        iterator.remove();
        System.out.println(names);
    }

}
