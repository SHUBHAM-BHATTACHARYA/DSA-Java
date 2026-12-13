package Set;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSet_Implementation {

    public static void main(String[] args) {

        // TreeSet: Automatically sorts elements (alphabetical/natural order)
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Cherry");
        treeSet.add("Apple"); // Duplicate ignored
        System.out.println("TreeSet (Sorted):          " + treeSet);
    }
}
