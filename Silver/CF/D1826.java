import java.util.*;
import java.io.*;

public class D1826 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int N;
        int [] Beauties;
        int [] Prefix, Suffix;
        for (int u=0;u<T;u++) {
            N = Integer.parseInt(br.readLine());
            Beauties = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {Beauties[i] = Integer.parseInt(st.nextToken());}
            Prefix = new int [N];
            Prefix[0] = Beauties[0] + 1;
            for (int i=1;i<N;i++) {
                Prefix[i] = Math.max(Beauties[i] + i + 1, Prefix[i-1]);
            }
            Suffix = new int [N];
            Suffix[N-1] = Beauties[N-1] - N;
            for (int i=N-2;i>=0;i--) {
                Suffix[i] = Math.max(Beauties[i] - i - 1, Suffix[i+1]);
            }
            int ans = 0;
            for (int i=1;i<N-1;i++) {
                ans = Math.max(Prefix[i-1] + Beauties[i] + Suffix[i+1], ans);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}