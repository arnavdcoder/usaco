import java.util.*;
import java.io.*;

public class Tandem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int ans = 0;
        for (int u=0;u<T;u++) {
            String S = br.readLine();
            int N = S.length();
            ans = 0;
            for (int i=0;i<=N;i+=2) {
                if (f(S, i, N)) {ans = Math.max(ans, i);}
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static boolean f(String S, int len, int N) {
        for (int i=0;i<N-len;i++) {
            String S1 = S.substring(i, i+(len/2));
            String S2 = S.substring(i+(len/2), i+len);
            System.out.println(S1 + " " + S2);
            for (int j=0;j<(len/2);j++) {
                if (S1.charAt(j)!=S2.charAt(j) && !(S1.charAt(j)=='?' || S2.charAt(j)=='?')) {return false;}
            }
        }
        return true;
    }
}
