import java.io.*;

public class Ssgentc {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("s.out"));
        long M = 1;
        int N = (int)(Math.random()*20)+1;
        System.out.println(N + " " + M);
        long [] a, b;
        a = new long[N]; b = new long[N];
        long ans = Integer.MAX_VALUE;
        String S1 = ""; String S2 = "";
        for (int i=0;i<N;i++) {
            a[i] = (long)(Math.random()*100)+1;
            b[i] = a[i] + (long)(Math.random()*100)+1;
            S1+=a[i] + " ";
            S2+=b[i] + " ";
            ans=Math.min(ans, Math.max(a[i], b[i]));           
        }
        System.out.println(S1);
        System.out.println(S2);
        pw.println(ans);
        pw.println(bs(a, b, N, M));
        pw.close();
    }
    public static boolean f(long [] a, long [] b, int N, long M, long mid) {
        long ans = 0;
        for (int i=0;i<a.length;i++) {
            if (a[i]>b[i]) {
                long nC = Math.min(M, (mid+a[i]-1)/a[i]);
                ans+=nC;
                long remain = mid-nC*a[i];
                if (remain>0) {
                    ans+=(remain+b[i]-1)/b[i];
                }
            } else {
                ans+=(mid+b[i]-1)/b[i];
            }
        }
        return ans<=N*M;
    }
    public static long bs(long [] a, long [] b, int N, long M) {
        long lo = 0;
        long hi = (long)Math.pow(10,18);
        while (lo<hi) {
            long mid = (lo+hi+1)/2;
            if (f(a, b, N, M, mid)) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
}
