import java.util.*;
import java.io.*;

public class Levelgen {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        PrintWriter pw = new PrintWriter(System.out);
        while (T-->0) {
            long N = Long.parseLong(br.readLine());
            long lo = N-1; long hi = N*(N-1)/2;
            while (lo<hi) {
                long sum = (lo+hi+1)/2;
                long x = sum-(N-1);
                long k = (long)Math.ceil(Math.sqrt(2*x+0.25)+0.5);
                if (N-1-k>=k+x)
                    lo = sum;
                else hi = sum-1;
            }
            pw.println(lo);
        }
        pw.close();
    }
}