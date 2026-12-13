package Map;

import java.util.*;

public class HashMap_Example {

    public static void Insertion(Map<String, Integer> stocks){
        stocks.put("Apple", 50);
        stocks.put("Banana", 30);
        stocks.put("Orange", 20);
        stocks.put("Apple", 60); // Overwrites existing value (50 -> 60)
        System.out.println(stocks);

        stocks.putIfAbsent("Banana", 100);
        stocks.putIfAbsent("Mango", 40);
        System.out.println(stocks);
    }

    public static void BulkInsertion(Map<String, Integer> stocks){
        Map<String, Integer> newShipment = Map.of("Grapes", 25, "Kiwi", 15);
        stocks.putAll(newShipment);
        System.out.println(stocks);
    }

    public static void Retrieval(Map<String, Integer> stocks){
        Integer appleQuantity = stocks.get("Apple");
        System.out.println(appleQuantity);
        Integer missingQty = stocks.get("Pineapple");
        System.out.println(missingQty);
        int safeQuantity = stocks.getOrDefault(stocks.get("Pineapple"),0);
        System.out.println(safeQuantity);
    }

    public static void checkExistance(Map<String, Integer> stocks){
        System.out.println("Has Mango? " + stocks.containsKey("Mango"));     // true
        System.out.println("Any item with qty 25? " + stocks.containsValue(25)); // true
        System.out.println("Total unique items: " + stocks.size());
    }

    public static void update(Map<String, Integer> stocks){
        stocks.replace("Orange", 35); // Updates Orange to 35
        stocks.replace("Orange", 35, 45); // Conditional replace: updates only if current value is 35
        stocks.replaceAll((fruit, qty) -> qty + 5); // Adds 5 to every value in the map
        System.out.println("After updates & +5 bonus: " + stocks);
    }

    public static void removal(Map<String, Integer> stocks){
        stocks.remove("Banana"); // Removes by key
        boolean removed = stocks.remove("Mango", 999); // Conditional remove: false (value is 45, not 999)
        System.out.println("Conditional remove success? " + removed);
        System.out.println("After removals: " + stocks);
    }

    public static void ViewsAndIteraton(Map<String, Integer> stocks){
        Set<String> keys = stocks.keySet();
        System.out.println(keys);

        Collection<Integer> values = stocks.values();
        System.out.println(values);

        // Approach1
        System.out.println("Approach1");
        for(Map.Entry<String, Integer> entry: stocks.entrySet()){
            System.out.println("Key = "+entry.getKey()+" Value = "+entry.getValue());
        }

        // Approach2
        System.out.println("Approach2");
        stocks.forEach((key, value) -> System.out.println("Key = "+key+" Value = "+value));

    }

    public static void Compute(Map<String, Integer> stocks){
        // computeIfAbsent: runs lambda only if key is missing
        stocks.computeIfAbsent("Papaya", key -> key.length() * 10); // Inserts Papaya=60

        // computeIfPresent: runs lambda only if key exists
        stocks.computeIfPresent("Kiwi", (key, val) -> val * 2); // Kiwi becomes (15+5)*2 = 40

        // compute: runs regardless (remaps or deletes if lambda returns null)
        stocks.compute("Grapes", (key, val) -> (val == null) ? 10 : val - 10); // 30 -> 20
    }

    public static void Merge(Map<String, Integer> stocks){
        stocks.merge("Apple", 10, Integer::sum); // Adds 10 to Apple (65 + 10 = 75)
        stocks.merge("Peach", 12, Integer::sum); // Inserts Peach=12 since it was absent
        System.out.println("After compute & merge: " + stocks);
    }

    public static void CloningAndClearing(Map<String, Integer> stocks){
        HashMap<String, Integer> backup = (HashMap<String, Integer>) ((HashMap<String, Integer>) stocks).clone();
        System.out.println(backup);

        stocks.clear();
        System.out.println(stocks);
    }


    public static void main(String[] args){

        // INITIALIZATION
        Map<String, Integer> stocks = new HashMap<>();

        // INSERTION (put & putIfAbsent)
        Insertion(stocks);

        // BULK INSERTION (putAll)
        BulkInsertion(stocks);

        // RETRIEVAL (get & getOrDefault)
        Retrieval(stocks);

        // CHECKING EXISTENCE & SIZE (containsKey, containsValue, size)
        checkExistance(stocks);

        // UPDATING VALUES (replace & replaceAll)
        update(stocks);

        // REMOVAL (remove)
        removal(stocks);

        // VIEWS & ITERATION (keySet, values, entrySet, forEach)
        ViewsAndIteraton(stocks);

        // COMPUTE OPERATIONS

        // MERGE OPERATIONS

        // CLONING & CLEARING (clone & clear)
        CloningAndClearing(stocks);
    }
}
