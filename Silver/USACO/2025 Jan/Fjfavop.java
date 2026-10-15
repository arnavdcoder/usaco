import java.util.*;
import java.io.*;

public class Fjfavop {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int [] a = new int[N];
            st = new StringTokenizer(br.readLine());
            long sum = 0;
            long min = 0;
            long ans = 0;
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
                a[i]%=M;
                ans+=Math.min(a[i], M-a[i]);
            }
            long avg = sum/N;
            int limit = Math.min(751, M);
            for (int i=0;i<limit;i++) {
                long cans = 0;
                long x = avg+i-limit/2;
                for (int j=0;j<N;j++) {
                    long rem = (a[j]-x+M)%M;
                    cans+=Math.min(rem, M-rem);
                }
                if (cans>=0) ans = Math.min(cans, ans);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}