import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st, st2;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken())%2;
            long [] a = new long[N+1];
            long [] b = new long[N];
            st = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            a[0] = 0;
            for (int i=0;i<N;i++) {
                a[i+1] = Long.parseLong(st.nextToken());
                b[i] = Long.parseLong(st2.nextToken());
                a[i+1]+=a[i];
            }
            long [] pmin = new long[N+1];
            for (int i=1;i<=N;i++) {
                pmin[i] = Math.min(a[i-1], pmin[i-1]);
            }
            long [] smax = new long[N+1];
            smax[N] = a[N];
            for (int i=N-1;i>=0;i--) {
                smax[i] = Math.max(smax[i+1], a[i]);
            }
            if (k==0) {
                long ans = Long.MIN_VALUE;
                for (int i=1;i<=N;i++) {
                    ans = Math.max(ans, smax[i]-pmin[i]);
                }
                pw.println(ans);
            } else {
                long ans = Long.MIN_VALUE;
                for (int i=1;i<=N;i++) {
                    ans = Math.max(ans, b[i-1]+smax[i]-pmin[i]);
                }
                pw.println(ans);
            }
        }
        pw.close();
    }
}