public class Q7_Check_Palindrome_String {

    // [Expected Approach] Using 2 Pointer Approach - O(n) Time and O(1) Space
    public static boolean checkPalindromeString(String original){
        int left = 0;
        int right = original.length() - 1;

        while(left<right){
            if(original.charAt(left) == original.charAt(right)){
                left++;
                right--;
            } else{
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]){
        String original = "abcba";

        // [Expected Approach] Using 2 Pointer Approach - O(n) Time and O(1) Space
        Boolean isPalindrome = checkPalindromeString(original);
        if(isPalindrome){
            System.out.println("String is palindrome");
        } else{
            System.out.println("String is not palindrome");
        }


        // Approach 2: Using builtin methods - O(n) Time and O(n) Space
        String reversed = new StringBuilder(original).reverse().toString();
        if(original.equalsIgnoreCase(reversed)){
            System.out.println("String is palindrome");
        } else{
            System.out.println("String is not palindrome");
        }
    }
}
