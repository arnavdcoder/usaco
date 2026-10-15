import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] a, b;
        StringTokenizer st, st1;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            a = new int[N];
            b = new int[N];
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
                b[i] = Integer.parseInt(st1.nextToken());
            }
            int ans = 0;
            for (int i=0;i<N-1;i++) {
                ans+=Math.max(0, a[i]-b[i+1]);
            }
            ans+=a[N-1];
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}