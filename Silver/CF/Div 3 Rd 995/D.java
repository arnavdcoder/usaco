import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        long [] a;
        long [] lx, lyp1;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            long sum = 0;
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            a = new long[N];
            lx = new long[N];
            lyp1 = new long[N];
            long anslx = 0;
            long anslyp1 = 0;
            long min = Long.parseLong(st.nextToken());
            long max = Long.parseLong(st.nextToken());
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                a[i] = Long.parseLong(st.nextToken());
                sum+=a[i];
            }
            Arrays.sort(a);
            //num = min-1
            long num = min;
            lx[0] = -1;
            int l = -1;
            for (int i=1;i<N;i++) {
                if (l==-1) {
                    int ltemp = i-1;
                    while (ltemp>-1 && sum-num-a[i]<a[ltemp]) ltemp--; 
                    ltemp++;
                    if (ltemp!=i) l = ltemp;
                } else {
                    while (l>-1 && sum-num-a[i]<a[l]) l--;
                    l++;
                }
                lx[i] = l;
                if (lx[i]!=-1) anslx+=i-lx[i];
            }
            num = max+1;
            lyp1[0] = -1;
            l = -1;
            for (int i=1;i<N;i++) {
                if (l==-1) {
                    int ltemp = i-1;
                    while (ltemp>-1 && sum-num-a[i]<a[ltemp]) ltemp--; 
                    ltemp++;
                    if (ltemp!=i) l = ltemp;
                } else {
                    while (l>-1 && sum-num-a[i]<a[l]) l--;
                    l++;
                }
                lyp1[i] = l;
                if (lyp1[i]!=-1) anslyp1+=i-lyp1[i];
            }
            pw.println(anslyp1-anslx);
        }
        pw.close();
        br.close();
    }
}
class Ans {
    int ind, high, low;
    public Ans(int i, int h) {
        ind =  i;
        high = h;
    }
}