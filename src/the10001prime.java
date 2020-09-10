public class the10001prime {
    /*
        By listing the first six prime numbers: 2, 3, 5, 7, 11, and 13, we can see that the 6th prime is 13.
        What is the 10001st prime number?
     */

    public static int primeNumber(int n) {
        boolean prime_flag;
        int recent_prime = 0;
        for(int i=2,prime_count=1; prime_count <= n; i++) {
            prime_flag = true;
            for(int k=2; k < i; k++) {
                if(i % k  == 0) {
                    prime_flag = false;
                }
            }
            // if integer i cannot be evenly divsible by anything other than 1 and itself its a prime;increment prime_count
            if(prime_flag == true ) {
                prime_count++;
                System.out.print(i + ", ");
                recent_prime = i;
            }
        }
        System.out.println();
        return recent_prime;
    }
    public static void main(String[] Args){
        int num = 10001;
        System.out.println("By listing the first "+ num +" prime numbers, we can see that the last prime is: "+ primeNumber(num));
    }
}
