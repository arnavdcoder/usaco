import java.util.*;
import java.io.*;

public class D1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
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
            int ans = 0;
            int bind = 0; int cind = 0;
            while (bind<N) {
                while (bind<N && b[bind]<=c[cind]) {
                    bind++;
                    ans++;
                }
                bind++;cind++;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}