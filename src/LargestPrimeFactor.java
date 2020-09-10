public class LargestPrimeFactor {
    /* Project Euler - Problem 3:
        The prime factors of 13195 are 5, 7, 13 and 29.
        What is the largest prime factor of the number 600851475143 ?

     */

    public static boolean isPrime(long o) {
        boolean isPrime = true;
        for (long j = 2; j < o/2; j++) {
            if (o % j == 0) {
                isPrime = false;
            }
        }
        return isPrime;
    }
    public static long listFactors(long n) {
        long maxFactor = 0;
        for (long i = 2; i < n/2; i++ ) {
            if (n % i == 0 && isPrime(i)) {
                System.out.print(i + ", ");
                maxFactor = i;
            }
        }
        System.out.println();
        return maxFactor;
    }
    public static void main(String[] Args) {
        long num = 600851475143L;
        System.out.println("the largest prime of " + num + " is: ");
        System.out.print(listFactors(num));
    }
}
