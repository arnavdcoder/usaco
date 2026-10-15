import java.util.*;
import java.io.*;

public class Bakery {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            br.readLine();
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long cke = Integer.parseInt(st.nextToken());
            long mfn = Integer.parseInt(st.nextToken());
            long [][] wants = new long[N][3];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                wants[i][0] = Long.parseLong(st.nextToken());
                wants[i][1] = Long.parseLong(st.nextToken());
                wants[i][2] = Long.parseLong(st.nextToken());
            }
            long sum = 0;
            long lo = 0;
            long hi = cke+mfn-2;
            while (lo<=hi) {
                long mid = (lo+hi)/2;
                boolean works = f(wants, mid, mfn, cke);
                if (works) {
                    hi = mid-1;
                    sum = mid;
                } else {
                    lo = mid+1;
                }
            }
            pw.println(sum);
        }
        pw.close();
    }
    public static boolean f(long [][] wants, long ans, long mfn, long cke) {
        long lowerBound = Math.max(1, cke-ans);
        boolean equals = true;
        long upperBound = Math.min(cke, cke+mfn-ans-1);
        for (int i=0;i<wants.length;i++) {
            long a = wants[i][0];
            long b = wants[i][1];
            long c = wants[i][2];
            if (a==b) {
                equals&=c>b*(mfn+cke-ans);
            } else if (a<b) {
                long val = -c+b*(mfn+cke-ans);
                val-=a+1-b;
                val/=(b-a);
                lowerBound = Math.max(lowerBound, val);
            } else if (a>b) {
                long val = c-b*(mfn+cke-ans);
                val/=(a-b);
                upperBound = Math.min(upperBound, val);
            }
        }
        return lowerBound<=upperBound&&equals;
    }
}