package StreamAPIs;// Java program using map() function
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
class FilterStream {

    public static void main(String[] args)
    {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10,20,23,40,70,45,67,84));
        System.out.println(numbers);

        List<Integer> evenNoList = numbers.stream()
                .filter(num -> num % 2 ==0)
                .collect(Collectors.toList());
        System.out.println(evenNoList);
    }
}