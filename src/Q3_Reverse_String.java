public class Q3_Reverse_String {

    // [Expected Approach] Using 2 Pointer Approach - O(n) Time and O(n) Space
    public static String reverseString(String original){
        char[] chars = original.toCharArray();

        int left = 0;
        int right = chars.length-1;

        while(left<right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        String reversed = new String(chars);
        return reversed;
    }

    public static void main(String args[]){
        String original = "shubham";

        // [Expected Approach] Using 2 Pointer Approach - O(n) Time and O(n) Space
        String reversed = reverseString(original);
        System.out.println(reversed);

        // Approach 2: Using builtin methods - O(n) Time and O(n) Space
        String reversed2 = new StringBuilder(original).reverse().toString();
        System.out.println(reversed2);
    }
}
