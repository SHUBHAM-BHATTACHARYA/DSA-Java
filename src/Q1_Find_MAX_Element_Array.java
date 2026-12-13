import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Q1_Find_MAX_Element_Array {

    // Approach 2: Using Linear Search - O(n) Time and O(1) Space
    public static int largestElement(List<Integer> list){
        if(list == null || list.isEmpty()){
            throw new IllegalArgumentException("List must not be empty");
        }
        int largest = list.get(0);
        for(int i=1; i<list.size();i++){
            if(list.get(i)>largest){
                largest = list.get(i);
            }
        }
        return largest;
    }

    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(20, 10, 20, 4, 100));

        // Approach 1: Using inbuilt Collections method
        int max_element1 = Collections.max(list);
        System.out.println(max_element1);

        // Approach 2: Calling the linear search method
        int max_element2 = largestElement(list);
        System.out.println(max_element2);


    }

}
