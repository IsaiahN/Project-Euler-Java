public class sumSquareDifferences {
    /*
    Project Euler - Problem 6
    https://projecteuler.net/problem=6
    The sum of the squares of the first ten natural numbers is,
    The square of the sum of the first ten natural numbers is,
    Hence the difference between the sum of the squares of the first ten natural numbers and the square of the sum is .
    Find the difference between the sum of the squares of the first one hundred natural numbers and the square of the sum.
     */

    public static int squareDifferences(int n) {
        int sumSquare = 0;
        int squareSum = 0;
        for(int i = 1; i<= n; i++) {
            sumSquare += (int)(Math.pow(i, 2));
            squareSum += i;
        }
        // Take sum of numbers and square it
        squareSum = (int)(Math.pow(squareSum, 2));

        //return difference between the two values
        return Math.abs(squareSum - sumSquare);
    }

    public static void main(String[] Args) {
        int num = 100;
        System.out.println("The sum of the squares of the first " + num + " natural numbers is: " + squareDifferences(num));
    }
}
