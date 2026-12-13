import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class Q11_Counting_frequencies_of_array_elements {

    // [Expected Approach] Using hashing - O(n) Time and O(k) Space for k unique element
    public static Map<Integer, Integer> countFreq(int[] arr){
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : arr){
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        return freqMap;
    }

    public static void main(String args[]){
        int[] arr = {10, 20, 10, 5, 20};

        // [Expected Approach] Using hashing - O(n) Time and O(k) Space for k unique element
        Map<Integer, Integer> freqMap = countFreq(arr);
        System.out.println(freqMap);
        freqMap.forEach((key, val)-> System.out.println(key+" occuars "+val+" times "));

        // using Java 8 Streams


    }
}
