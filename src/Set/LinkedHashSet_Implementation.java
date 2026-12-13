package Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSet_Implementation {

    public static void main(String[] args) {

        // LinkedHashSet: Maintains the exact order elements were inserted
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Banana");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Cherry");
        linkedHashSet.add("Apple"); // Duplicate ignored
        System.out.println("LinkedHashSet (Insertion): " + linkedHashSet);
    }
}
