import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        while (T-->0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int l = K-1; int r = N-l-1;
            pw.println(1+calc(N, M, l, r));
        }
        pw.close();
    }
    public static int calc(int N, int M, int l, int r) {
        int lo = 0;
        int hi = N-1;
        while (lo<hi) {
            int mid = (lo+hi+1)/2;
            int rcur = mid/2;
            if (rcur>r) rcur = r;
            int lcur = mid-rcur;
            if (lcur>l) {
                lcur = l;
                rcur = mid-lcur;
            }
            int time = Math.max(2*lcur-1, 0)+Math.max(2*rcur-1, 0);
            if (lcur>0 && rcur>0) {
                int lfirst = 2*lcur-1+rcur+Math.max(0, rcur-lcur);
                int rfirst = 2*rcur-1+lcur+Math.max(0, lcur-rcur);
                time = Math.min(time, Math.min(lfirst, rfirst));
            }
            if (rcur>r) time = Integer.MAX_VALUE;
            if (time<=M) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
}