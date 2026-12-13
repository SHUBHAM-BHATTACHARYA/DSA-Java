package StreamAPIs;// Java program using map() function
import java.util.*;
import java.util.stream.Collectors;

class SortedStream {

    public static void Example1(){
        List<Integer> numlist = new ArrayList<>(Arrays.asList(1,34,56,78,8,3,2));

        List<Integer> sortedList = numlist.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedList);

        List<Integer> reverseSortedList = numlist.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(reverseSortedList);
    }

    public static void Example2(){

        List<String> namelist = new ArrayList<>(Arrays.asList("Kunal","Karna","Rishabh","Rangey"));

        List<String> sortedList = namelist.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedList);

        List<String> reverseSortedList = namelist.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(reverseSortedList);

    }

    public static void main(String[] args)
    {
        Example1();
        Example2();
    }
}