import java.util.*;
import java.io.*;

public class P3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            int ans = Integer.MAX_VALUE;
            int additive = 0;
            for (int i=1;i<2e4;i++) {
                int cur = additive;
                //Value
                cur+=Math.abs(x-i);
                //y
                if (y/i==0) cur+=i-y;
                else cur+=Math.min(y%i, i-(y%i));
                //z
                if (z/i==0) cur+=i-z;
                else cur+=Math.min(z%i, i-(z%i));
                //Total
                ans = Math.min(ans, cur);
            }
            additive = 1;
            for (int i=1;i<2e4;i++) {
                int cur = additive;
                //Value
                cur+=Math.abs(y-i);
                //x
                if (x/i==0) cur+=i-x;
                else cur+=Math.min(x%i, i-(x%i));
                //z
                if (z/i==0) cur+=i-z;
                else cur+=Math.min(z%i, i-(z%i));
                //Total
                ans = Math.min(ans, cur);
            }
            for (int i=1;i<2e4;i++) {
                int cur = additive;
                //Value
                cur+=Math.abs(z-i);
                //y
                if (y/i==0) cur+=i-y;
                else cur+=Math.min(y%i, i-(y%i));
                //x
                if (x/i==0) cur+=i-x;
                else cur+=Math.min(x%i, i-(x%i));
                //Total
                ans = Math.min(ans, cur);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}