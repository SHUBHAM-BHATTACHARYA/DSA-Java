package List;

import java.util.*;

public class ArrayList_Example {

    public static void add(List<String> languages){
        languages.add("Java");
        languages.add("python");
        System.out.println(languages);
    }

    public static void insertAtIndex(List<String> languages){
        languages.add(1, "C++");
        System.out.println(languages);
    }

    public static void accessing(List<String> languages){
        String name = languages.get(0);
        System.out.println(name);
    }

    public static void updating(List<String> languages){
        languages.set(2, "Rust");
        System.out.println(languages);
    }

    public static void searching(List<String> languages){
        boolean hasElem = languages.contains("Java");
        System.out.println(hasElem);

        int idx = languages.indexOf("Rust");
        System.out.println(idx);
    }

    public static void removing(List<String> languages){
        languages.remove(1);
        languages.remove("Rust");
        System.out.println(languages);
    }

    public static void bulkAdd(List<String> languages){
        languages.addAll(Arrays.asList("Go", "Kotlin"));
        System.out.println(languages);
    }

    public static void sort(List<String> languages){
        Collections.sort(languages);
        System.out.println(languages);
    }

    public static void count(List<String> languages){
        int count = languages.size();
        System.out.println(count);
    }

    public static void iterate(List<String> languages){
        // example1
        for(String language: languages){
            System.out.println(language);
        }

        //example2
        for(int i=0; i<languages.size(); i++){
            System.out.println(languages.get(i));
        }
    }

    public static void clear(List<String> languages){
        languages.clear();
        System.out.println(languages);
    }


    public static void main(String[] args){
        // Creating new ArrayList
        List<String> languages = new ArrayList<>();

        // Adding elements
        add(languages);

        // inserting at particular index
        insertAtIndex(languages);

        // Accessing
        accessing(languages);

        // updating at particular index
        updating(languages);

        // Searching element
        searching(languages);

        // Removing element
        removing(languages);

        // Bulk Add element
        bulkAdd(languages);

        // Sorting
        sort(languages);

        // Count Element
        count(languages);

        // Iterate the List
        iterate(languages);

        // Clear all element
        clear(languages);
    }
}
