import java.util.*;
import java.io.*;

public class Transpairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long c = Long.parseLong(st.nextToken());
            long d = Long.parseLong(st.nextToken());
            long ans = -1;
            boolean reached = false;
            long tot = 0;
            while (c>a || d>b) {
                if (c>d) {
                    long ops = Math.min(c/d, (c-a)/d);
                    tot+=ops;
                    c-=ops*d;
                    if (d<c) break;
                } else if (c<d) {
                    long ops = Math.min(d/c, (d-b)/c);
                    tot+=ops;
                    d-=ops*c;
                    if (c<d) break;
                } else {
                    break;
                }
            }
            if (a==c && b==d) reached = true;
            pw.println(reached ? tot : -1);
        }
        pw.close();
        br.close();
    }
}