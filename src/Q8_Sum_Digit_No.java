public class Q8_Sum_Digit_No {

    // [Expected Approach] a simple iterative loop using modular arithmetic O(logn) time and O(1) space
    public static int calculateSumOfDigit(int number){
        int sum = 0;

        while(number > 0){
            int lastDigit = number % 10;
            sum += lastDigit;
            number /= 10;
        }
        return sum;
    }

    public static void main(String args[]){
        int number = 12345;

        // [Expected Approach] a simple iterative loop using modular arithmetic O(logn) time and O(1) space
        int sumOfDigit = calculateSumOfDigit(number);
        System.out.println(sumOfDigit);

        // using Java 8 Streams
        int sumOfDigit2 = String.valueOf(Math.abs(number))
                .chars()
                .map(Character::getNumericValue)
                .sum();
        System.out.println(sumOfDigit2);
    }
}
