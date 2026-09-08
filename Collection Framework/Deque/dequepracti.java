package Deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class dequepracti {
    public static void main(String[] args) {
        Deque<Integer> de = new ArrayDeque<>();
        de.add(20);
        de.addFirst(1);
        de.addLast(0);
        de.add(59);
        de.add(44);
        de.add(22);
        System.out.println(de.contains(1));
        System.out.println(de);
        de.removeFirst();
        System.out.println(de);
        de.removeLast();
        System.out.println(de.peekFirst());
        System.out.println(de);
        de.peekLast();
        System.out.println(de);
// ALSO works as stack
        de.push(29);
        de.push(26);
        de.push(27);
        de.push(28);
        de.pop();
        System.out.println(de);
    }
}

// Queue behaviour - FIFO
// Statck behaviour - LIFO
//ArrayList  → general List
//LinkedList → List / Deque
//HashSet    → unique
//LinkedHashSet → unique + insertion order
//TreeSet    → unique + sorted
//PriorityQueue → priority-based removal
//ArrayDeque → queue / stack / double-ended operations