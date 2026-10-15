import java.util.*;
import java.io.*;

public class Loan {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("loan.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("loan.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long N = Long.parseLong(st.nextToken());
        long K = Long.parseLong(st.nextToken());
        long M = Long.parseLong(st.nextToken());
        br.close();
        pw.println(bs(N, M, K));
        pw.close();
    }
    public static boolean f(long N, long M, long K, long X) {
        long D = 0;long G = 0;long toAdd = 0;
        while (toAdd!=M && G<N && D<K) {
            toAdd = Math.max(Math.floorDiv(N-G, X), M);
            G+=toAdd;
            D++;
        }
        return (G+((K-D)*M))>=N;
    }
    public static long bs(long N, long M, long K) {
        long lo = 1;
        long hi = (long) Math.ceil(N/M);
        while (lo < hi) {
            long mid = (lo + hi + 1)/2;
            if (f(N, M, K, mid)) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
}