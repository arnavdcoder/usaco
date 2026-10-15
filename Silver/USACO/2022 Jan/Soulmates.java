import java.util.*;
import java.io.*;

public class Soulmates {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        for (int i=0;i<N;i++) {
            StringTokenizer st= new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            pw.println(solve(a, b));
        }
        pw.close();
    }
    public static long solve(long a, long b) {
        if (a==b) {return 0;}
        long extra = 0;
        if (a>b) {
            if ((a & 1) == 1) {
                a++;extra++;
            }
            a>>=1;
            return solve(a, b)+1+extra;
        } else if (a<=(b/2)) {
            if ((b&1)==1) {
                b--;extra++;
            }
            b>>=1;
            return solve(a, b) + 1 + extra;
        } else { //b/2 < a < b
            long d = b - a;
            if ((a & 1) == 1) {a++;extra++;}
            if ((b&1)==1) {b--;extra++;}
            a>>=1;
            b>>=1;
            return Math.min(d, solve(a, b)+2+extra);
        }
    }
}