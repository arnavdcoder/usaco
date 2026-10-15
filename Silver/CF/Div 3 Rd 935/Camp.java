import java.util.*;
import java.io.*;

public class Camp {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long c = Long.parseLong(st.nextToken());
            long ans = a;
            if (b%3==1) {
                if (c>=2) {
                    b+=2;
                    c-=2;
                    ans+=(b/3);
                    ans+=Math.ceil((double)c/3);
                    pw.println(ans);
                }
                else {
                    pw.println(-1);
                }
            } else if (b%3==2) {
                if (c>=1) {
                    b+=1;
                    c-=1;
                    ans+=(b/3);
                    ans+=Math.ceil((double)c/3);
                    pw.println(ans);
                }
                else {
                    pw.println(-1);
                }
            } else {
                ans+=(b/3);
                ans+=Math.ceil((double)c/3);
                pw.println(ans);
            }
        }
        pw.close();
        br.close();
    }
}