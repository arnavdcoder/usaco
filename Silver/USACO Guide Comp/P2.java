import java.util.*;
import java.io.*;

public class P2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            StringBuilder ans = new StringBuilder();
            ans.append(N);
            int lo = 1;
            int hi = N-1;
            for (int i=0;i<N-1;i++) {
                ans.append(" ");
                if (i%2==0) {
                    ans.append(lo++);
                } else ans.append(hi--);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
