package Set;

import java.util.HashSet;
import java.util.Set;

public class HashSet_Implementation {

    public static void main(String[] args) {

        // HashSet: Unordered, fastest performance (O(1))
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Banana");
        hashSet.add("Apple");
        hashSet.add("Cherry");
        hashSet.add("Apple"); // Duplicate ignored
        System.out.println("HashSet (Unordered):       " + hashSet);
    }
}
