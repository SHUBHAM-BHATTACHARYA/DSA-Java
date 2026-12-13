import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Q15_Remove_Duplicate_Elements_From_Sorted_Array {

    // [Expected Approach] using Left and Right pointer - O(n) Time and O(1) Space
    public static int removeDuplicateFromSortedArray(int[] arr){
        int left = 0;
        int right = 1;

        for(right = 1; right < arr.length ; right++){
            if(arr[left] != arr[right]){
                left++;
                arr[left] = arr[right];
            }
        }
        return left+1;
    }

    // [Approach 2] single traversal of Array and store unique element in a new Arraylist - O(n) Time and O(n) Space
    public static ArrayList<Integer> removeDuplicateFromSortedArrayArrayList(int[] arr){
        ArrayList<Integer> finalArrayList = new ArrayList<>();
        finalArrayList.add(arr[0]);
        for(int i = 1; i < arr.length ; i++){
            if(arr[i] != arr[i-1]){
                finalArrayList.add(arr[i]);
            }
        }
        return finalArrayList;
    }

    public static void main(String args[]){
        int[] arr = {1, 2, 2, 3, 4, 4, 4, 5, 5};

        // [Expected Approach] using Left and Right pointer - O(n) Time and O(1) Space
        int noOfUniqueueElement = removeDuplicateFromSortedArray(arr);
        System.out.println(noOfUniqueueElement);

        // [Approach 2] single traversal of Array and store unique element in a new Arraylist - O(n) Time and O(n) Space
        int[] arr2 = {1, 2, 2, 3, 4, 4, 4, 5, 5};
        ArrayList<Integer> finalList = removeDuplicateFromSortedArrayArrayList(arr2);
        System.out.println(finalList);

    }
}
