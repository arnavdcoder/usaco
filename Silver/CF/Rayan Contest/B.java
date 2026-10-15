import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            int ans = 0;
            for (int i=0;i<N;i++) {
                if (S.charAt(i)=='1') continue;
                int tot = 0;
                while (i<N && S.charAt(i)=='0') {
                    i++;tot++;
                    if (tot>=M) {
                        i+=K-1;
                        tot = 0;
                        ans++;
                    }
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
}