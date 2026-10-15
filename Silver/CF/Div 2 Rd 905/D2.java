import java.util.*;
import java.io.*;

public class D2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int N, M;
        int [] b, c;
        StringTokenizer st, st1;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            b = new int[N];
            c = new int[N];
            c[0] = 1;
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            b[0] = Integer.parseInt(st1.nextToken());
            for (int i=1;i<N;i++) {
                c[i] = Integer.parseInt(st.nextToken());
                b[i] = Integer.parseInt(st1.nextToken());
            }
            Arrays.sort(c);
            Arrays.sort(b);
            int ans = f(1, b, c);
            int tp = bs(ans, b, c, M);
            long toPrint = (long)ans*tp + (long)(M-tp)*(ans+1);
            pw.println(toPrint);
        }
        pw.close();
        br.close();
    }
    public static int bs(int ans, int [] b, int [] c, int M) {
        int lo = 1;
        int hi = M;
        while (lo<hi) {
            int mid = lo + (hi-lo+1)/2;
            if (f(mid, b, c)>ans) {
                hi = mid-1;
            } else {
                lo = mid;
            }
        }
        return lo;
    }
    public static int f(int mid, int [] b, int[] c) {
        int [] use = c.clone();
        use[0] = mid;
        Arrays.sort(use);
        int toReturn=0;
        int bind = 0; int cind = 0;
        while (bind<b.length) {
            while (bind<b.length && b[bind]<=use[cind]) {
                bind++;
                toReturn++;
            }
            bind++;cind++;
        }
        return toReturn;
    }
}