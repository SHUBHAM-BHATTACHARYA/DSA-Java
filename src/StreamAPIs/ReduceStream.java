package StreamAPIs;// Java program using map() function
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class ReduceStream {

    public static void Example1(){
        List<String> numList = new ArrayList<>(Arrays.asList("Kunal","Karna","Rishabh"));
        System.out.println(numList);

        Optional<String> numString = numList.stream()
                .reduce((num1, num2) -> num1 + "-" + num2);
        System.out.println(numString);
    }

    public static void Example2(){
        List<Integer> numList = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        int sum = numList.stream()
                .reduce(0, (num1, num2)-> num1+num2);
        System.out.println(sum);

        int product = numList.stream()
                .reduce(1, (num1, num2)-> num1*num2);
        System.out.println(product);

    }

    public static void main(String[] args)
    {
        Example1();
        Example2();
    }
}