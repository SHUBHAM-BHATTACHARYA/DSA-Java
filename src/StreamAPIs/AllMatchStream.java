package StreamAPIs;// Java program using map() function

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class AllMatchStream {

    public static void Example1(){
        List<Integer> numlist = new ArrayList<>(Arrays.asList(1,34,56,78,8,3,2));

        boolean result = numlist.stream()
                .allMatch(num -> num % 2 == 0);
        System.out.println(result);
    }

    public static void Example2(){

        List<String> namelist = new ArrayList<>(Arrays.asList("Kunal","Karna","Rishabh","Rangey"));

        boolean result = namelist.stream()
                .allMatch(name -> name.startsWith("R"));
        System.out.println(result);

    }

    public static void main(String[] args)
    {
        Example1();
        Example2();
    }
}