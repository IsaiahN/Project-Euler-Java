public class multiplesOfThreeAndFive {
   /*
   Project Euler - Problem 1:
   https://projecteuler.net/problem=1
   If we list all the natural numbers below 10 that are multiples of 3 or 5,
   we get 3, 5, 6 and 9. The sum of these multiples is 23.

   Find the sum of all the multiples of 3 or 5 below 1000.
   */

   public static int getMultipleSum(int limit){
       int sum = 0;
       for (int i = 0; i < limit; i++) {
           if (i % 5 == 0 || i % 3 == 0) {
               sum += i;
           }
       }
       return sum;
   }
   public static void main(String[] Args) {
       System.out.println("Sum of All Multiples of 3 or 5 below: " + getMultipleSum(1000));
   }
}
