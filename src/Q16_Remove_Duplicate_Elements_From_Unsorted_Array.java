import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Q16_Remove_Duplicate_Elements_From_Unsorted_Array {

    // [Expected Approach] using LinkedHashSet - O(n) Time and O(n) Space for the extra set
    public static int[] removeDuplicateFromUnsortedArray(int[] arr){

        // We use LinkedHashSet over other sets like HashSet or TreeSet
        // because it is the only Set implementation that preserves the original insertion order
        // while maintaining O(1) lookup speed.
        Set<Integer> set = new LinkedHashSet<>();

        for(int num: arr){
            set.add(num);
        }

        // Convert the Set back into an int[] array
        int[] uniqueArray = new int[set.size()];
        int i = 0;
        for(int num: set){
            uniqueArray[i] = num;
            i++;
        }

        return uniqueArray;

    }

    public static void main(String args[]){
        int[] arr = {1, 2, 5, 1, 7, 2, 4, 2};

        // [Expected Approach] using LinkedHashSet - O(n) Time and O(n) Space for the extra set
        int[] uniqueArray = removeDuplicateFromUnsortedArray(arr);
        System.out.println(Arrays.toString(uniqueArray));

        // Java 8 Stream API - O(n) Time and O(n) Space
        int[] arr2 = {1, 2, 5, 1, 7, 2, 4, 2};
        int[] uniqueArray2 = Arrays.stream(arr2).distinct().toArray();
        System.out.println(Arrays.toString(uniqueArray2));
    }
}
