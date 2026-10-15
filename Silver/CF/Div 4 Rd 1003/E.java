import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            String c1 = "1";
            int c1max = M;
            String c2 = "0";
            int c2max = N;
            if (N>M) {
                c1 = "0";
                c2 = "1";
                c1max = N;
                c2max = M;
            }
            String ans = "";
            for (int i=0;i<K;i++) {
                ans+=c1;
                c1max--;
            }
            for (int i=0;i<c1max;i++) {
                ans+=c2+c1;
                c2max--;
            }
            for (int i=0;i<c2max;i++) ans+=c2;
            if (ans.length()==N+M) pw.println(ans);
            else pw.println(-1);
        }
        pw.close();
        br.close();
    }
}