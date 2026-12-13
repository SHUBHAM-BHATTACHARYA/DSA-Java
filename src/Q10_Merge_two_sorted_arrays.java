import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.IntStream;

public class Q10_Merge_two_sorted_arrays {

    // [Expected Approach] Two Pointer Merge - O(n + m) Time and O(n + m) Space
    public static int[] mergeTwoSortedArray(int[] arr1, int[] arr2){
        int i = 0;
        int j = 0;
        int k = 0;

        int n = arr1.length;
        int m = arr2.length;

        int[] merged = new int[n+m];

        while(i<n && j<m){
            if(arr1[i] <= arr2[j]){
                merged[k] = arr1[i];
                i++;
                k++;
            } else{
                merged[k] = arr2[j];
                j++;
                k++;
            }
        }

        while(i < n){
            merged[k] = arr1[i];
            i++;
            k++;
        }

        while(j < m){
            merged[k] = arr2[j];
            j++;
            k++;
        }

        return merged;
    }

    public static void main(String args[]){
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        // [Expected Approach] Two Pointer Merge - O(n + m) Time and O(n + m) Space
        int[] result = mergeTwoSortedArray(arr1, arr2);
        System.out.println(Arrays.toString(result));

        // using Java 8 Streams
        int merged[] = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .sorted()
                .toArray();
        System.out.println(Arrays.toString(merged));

    }
}
