public class SpecialPythagoreanTriplet {
    /*
        Project Euler - Problem 9
        https://projecteuler.net/problem=9
        A Pythagorean triplet is a set of three natural numbers, a < b < c, for which,

        a^2 + b^2 = c^2
        For example, 3^2 + 4^2 = 9 + 16 = 25 = 5^2.

        There exists exactly one Pythagorean triplet for which a + b + c = 1000.
        Find the product abc.
     */
    public static double PythagoreanTriplet(int n) {
        double c = 0;
        // Take sqrt of n as any factor cannot be more than this.
        for (int i =n; i > 0; i--) {
            for (int j =i; j > 0; j--) {
                    c = Math.sqrt(Math.pow(i, 2) + Math.pow(j, 2));
                      if (i+j+c == n) {
                          System.out.println( i + "^2 + " + j + "^2 = " + Math.sqrt(Math.pow(i, 2) + Math.pow(j, 2)));
                          return i*j*c;
                      }
            }
        }
        return c;
    }

    public static void main (String[] Args) {
        System.out.println("Product is: "+ PythagoreanTriplet(1000));
    }
}
