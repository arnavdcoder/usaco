import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException  {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N =Integer.parseInt(br.readLine());
        int [] v = new int[N+1];
        long [] pref  = new long[N+1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=1;i<=N;i++) {
            v[i] = Integer.parseInt(st.nextToken());
            pref[i] = v[i]+pref[i-1];
        }
        long [] list = new long[N+1];
        for (int i=1;i<=N;i++) {
            list[i] = Math.max(list[i-1], (pref[i]+i-1)/i);
        }
        for (int i=1;i<=N;i++) {
            list[i] = Math.max(list[i], (pref[N]+i-1)/i);
        }
        //System.out.println(Arrays.toString(list));
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            int t = Integer.parseInt(br.readLine());
            if (t<list[N]) {
                pw.println(-1);
                continue;
            }
            int lo = 1;
            int hi = N;
            int ans = -1;
            while (lo<=hi) {
                int mid = (lo+hi)/2;
                if (list[mid]>t) {
                    lo = mid+1;
                } else {
                    hi = mid-1;
                    ans = mid;
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
}