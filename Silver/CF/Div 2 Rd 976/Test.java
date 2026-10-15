import java.io.*;
import java.lang.Math;

public class Test {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //Input: 999999999999999999 = 10^18 - 1
        long K = Long.parseLong(br.readLine());
        long x = (long)(Math.sqrt(K));
        //x is being rounded up to 10^9, where it should actually be 10^9-1
        //Math.sqrt takes a double value
        //Turning 999999999999999999 into a double rounds it up to 10^18
        System.out.println(x);
    }
    //I also tried implementing this sqrt function with binary search, but it also resulted in an incorrect answer
    public static long binarySearchSqrt(long x)
    {
        // Base Cases
        if (x == 0 || x == 1)
            return x;

        // Do Binary Search for floor(sqrt(x))
        long start = 1, end = x / 2, ans = 0;
        while (start <= end) {
            long mid = (start + end) / 2;

            // If x is a perfect square
            if (mid * mid == x)
                return mid;

            // Since we need floor, we update answer when
            // mid*mid is smaller than x, and move closer to
            // sqrt(x)
            if (mid * mid < x) {
                start = mid + 1;
                ans = mid;
            }
            else // If mid*mid is greater than x
                end = mid - 1;
        }
        return ans;
    }	
}
