public class LargestPalindromeFactor {
     /* Project Euler - Problem 4
     https://projecteuler.net/problem=4
     A palindromic number reads the same both ways.
     The largest palindrome made from the product of two 2-digit numbers is 9009 = 91 × 99.

     Find the largest palindrome made from the product of two 3-digit numbers.

     */
    public static boolean isPalindrome(String value) {
        for (int k = 0; k < value.length()/2; k++ ) {
            if (value.charAt(k) != value.charAt(value.length()-k-1)) {
                return false;
            }
        }
        return true;
    }

    public static String largestPalindrome(int digits) {
        //Example if 2 digits, it goes to 10^2 = 100 10^3 = 1000, etc...
        String sum;
        int maxSum = 0;
        int ival = 0;
        int jval = 0;
        for (int i = (int) (Math.pow(10, digits) - 1); i >= (int) (Math.pow(10, digits - 1)); i--) {
            for (int j = (int) (Math.pow(10, digits) - 1); j >= (int) (Math.pow(10, digits - 1)); j--) {
                if (maxSum < i*j) {
                    sum = Integer.toString(i * j);
                    //System.out.println(i+"*"+j+" = "+ sum);
                    if (isPalindrome(sum)) {
                        maxSum = i * j;
                        ival = i;
                        jval = j;
                    }
                }
            }
        }
        return maxSum + " = " + jval + " * " + ival;
    }

    public static void main(String[] Args) {
        int digits = 3;
        System.out.println("The largest palindrome made from the product of two "+ digits +"-digit numbers is " +largestPalindrome(digits));
    }
}
