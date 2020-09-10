public class smallestMultiple {
    /* Project Euler - Problem 5
    https://projecteuler.net/problem=5
    2520 is the smallest number that can be divided by each of the numbers from 1 to 10 without any remainder.
    What is the smallest positive number that is evenly divisible by all of the numbers from 1 to 20?
    */
    public static boolean evenlyDivisible(int range, int num) {
        for (int i=1; i <= range; i++) {
            if(num % i != 0 ) {
                // If any value in range is not evenly divisible, return false
                return false;
            }
        }
        return true;
    }

    public static int smallestNumber(int range) {
        for (int i=1; ;i++) {
            if (evenlyDivisible(range, i)) {
                return i;
            }
        }
    }

    public static void main(String[] Args) {
        int range = 20;
        System.out.println( smallestNumber(range) + " is the smallest number that can be divided by each of the numbers from 1 to "+ range +" without any remainder.");
    }
}
