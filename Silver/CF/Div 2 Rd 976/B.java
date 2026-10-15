import java.util.*;
import java.io.*;
import java.lang.Math;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            long K = Long.parseLong(br.readLine());
            long x = (long)sqrt(K);
            System.out.println(x);
            //if (K>Math.pow(10,15)) x--;
            K+=x;
            while ((long)(sqrt(K))-x>0) {
                long z = (long) sqrt(K);
                //if (K>Math.pow(10,15)) z--;
                K+=z-x;
                x = z;
            }
            pw.println(K);
        }
        pw.close();
        br.close();
    }
    public static long sqrt(long x)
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