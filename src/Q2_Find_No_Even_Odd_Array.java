import java.util.*;

public class Q2_Find_No_Even_Odd_Array {

    // Approach 1: Using Linear Search - O(n) Time and O(1) Space
    public static int[] getEvenNo(List<Integer> list){
        int evenNo = 0;
        int oddNo = 0;
        for(int i=0; i<list.size();i++){
            if(list.get(i) % 2 == 0){
                evenNo+=1;
            } else{
                oddNo+=1;
            }
        }
        return new int[]{evenNo, oddNo};
    }

    // Approach 2: Using HashMap - O(n) Time and O(1) Space
    public static Map<String, Integer> getEvenOddCountHashmap(List<Integer> list){
        int evenNo = 0;
        int oddNo = 0;

        for(int i=0; i<list.size();i++){
            if(list.get(i) % 2 == 0){
                evenNo+=1;
            } else{
                oddNo+=1;
            }
        }

        Map<String, Integer> counts = new HashMap<>();
        counts.put("even", evenNo);
        counts.put("odd", oddNo);

        return counts;
    }

    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(20, 10, 20, 1, 100, 3));

        // Approach 1: Using Linear Search - O(n) Time and O(1) Space
        int[] counts1 = getEvenNo(list);
        System.out.println("evenNo= "+ counts1[0] + ", oddNo= "+counts1[1]);

        // Approach 2: Using HashMap - O(n) Time and O(1) Space
        Map<String, Integer> counts2 = getEvenOddCountHashmap(list);
        System.out.println("evenNo= "+ counts2.get("even") + ", oddNo= "+ counts2.get("odd"));
    }
}
