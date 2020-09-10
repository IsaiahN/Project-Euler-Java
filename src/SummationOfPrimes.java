import java.math.BigInteger;
public class SummationOfPrimes {
    /*
        Project Euler - Problem 10
        https://projecteuler.net/problem=10
        The sum of the primes below 10 is 2 + 3 + 5 + 7 = 17.
        Find the sum of all the primes below two million.
    */
    public static void primeList(int limit) {
        BigInteger sum = BigInteger.ZERO;
        BigInteger val = BigInteger.ZERO;
        boolean pflag;
        for (int i = 2; i < limit; i++) {
            pflag = true;
            for(int j = 2; j < i; j++) {
                if(i % j == 0) {
                    pflag = false;
                    break;
                }
            }
            if (pflag == true) {
                val = new BigInteger(String.valueOf(i));
                sum = sum.add(val);
                System.out.println("+ " + i + " = " + sum.toString());
            }
        }
        System.out.println("final sum = " + sum.toString());
    }

    public static void main(String[] Args) {
     primeList(2000000);
    }
}

