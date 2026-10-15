import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st, st1, st2;
        long [] A, C;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            long H = Long.parseLong(st.nextToken());
            int N = Integer.parseInt(st.nextToken());
            A = new long[N];
            C = new long[N];
            for (int i=0;i<N;i++) {
                A[i] = Long.parseLong(st1.nextToken());
                C[i] = Long.parseLong(st2.nextToken());
            }
            pw.println(bs(A, C, H));
        }
        pw.close();
        br.close();
    }
    public static long bs(long [] A, long [] C, long H) {
        long lo = 1;
        long hi = (long)Math.pow(10,11);
        while (lo < hi) {
			long mid = lo + (hi - lo) / 2;
			if (f(mid, A, C, H)) {
				hi = mid;
			} else {
				lo = mid + 1;
			}
		}
		return lo;
    }
    public static boolean f(long t, long[] A, long[] C, long H) {
        long sum = 0;
        for (int i=0;i<A.length;i++) {
            long toAdd=(t-1)/C[i];
            toAdd+=1;toAdd*=A[i];
            sum+=toAdd;
            if (sum>=H) break;
        }
        return sum>=H;
    }
}