/**
 *
 * @author MoaathAlrajab
 */
public class Homework09 {

    public static void main(String[] args) {
        int targetDivisors = 100; // Find the first triangle number with over 100 divisors
        long triangleNumber = 0;
        int i = 1;

        while (true) {
            triangleNumber = getTriangleNumber(i);
            int divisors = countDivisors(triangleNumber);

            if (divisors > targetDivisors) {
                System.out.println("The first triangle number with over " + targetDivisors + " divisors is: " + triangleNumber);
                System.out.println("It has " + divisors + " divisors.");
                break;
            }
            i++;
        }
    }

    // Method to compute the nth triangle number
    public static long getTriangleNumber(int n) {
        return (long) n * (n + 1) / 2;
    }

    // Method to count the number of divisors of a number
    public static int countDivisors(long num) {
        int count = 0;
        long sqrt = (long) Math.sqrt(num);

        for (long i = 1; i <= sqrt; i++) {
            if (num % i == 0) {
                count += 2; // i and num/i are both divisors
            }
        }

        // Adjust if num is a perfect square
        if (sqrt * sqrt == num) {
            count--;
        }

        return count;
    }
}
    
    // ToDo 01:  Write an algorithm to solve the following problem
    /*
We can see that 28 is the first triangle number to have over five divisors.

What is the value of the first triangle number to have over one hundred divisors?
the value of the first tringal number to have over one hundred divisors is 73920 with 112 divisors.
    */
    
    

