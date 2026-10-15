import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st, st2;
        long [] q, r;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long k = Long.parseLong(st.nextToken());
            q = new long[N];
            r = new long[N];
            st = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                q[i] = Long.parseLong(st.nextToken());
                r[i] = Long.parseLong(st2.nextToken());
            }
            Arrays.sort(q);
            Arrays.sort(r);
            int left = 0;
            int right = N-1;
            int ans = 0;
            while (left<N && right>=0) {
                long x = (r[right]+1)*q[left]+r[right];
                long y = r[right]+1;
                if (x>y && x<=k) {
                    ans++;
                    left++;
                    right--;
                } else {
                    right--;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}