import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

public class Q12_Second_Largest_Element_Array {

    public static int findSecondLargestElement(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > largest){
                secondLargest = largest;
                largest = num;
            } else if(num > secondLargest){
                secondLargest = num;
            }
        }
        return secondLargest;
    }

    public static void main(String args[]){
        int[] arr = {12, 35, 1, 10, 34, 1};

        // [Expected Approach] One Pass Search - O(n) Time and O(1) Space
        int secondLargestElem = findSecondLargestElement(arr);
        System.out.println(secondLargestElem);

        // using Java 8 Streams O(nlogn) Time and O(n) Space
        int secondLargestElementStream = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);
        System.out.println(secondLargestElementStream);
    }
}
