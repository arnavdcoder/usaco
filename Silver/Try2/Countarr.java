import java.util.*;
import java.io.*;

public class Countarr {
    public static void main(String[] args) throws IOException {
        long p = 998244353L;
        long [] fact = new long[200001];
        fact[0] = 1;
        for (int i=1;i<fact.length;i++) fact[i] = (fact[i-1]*i)%p;
        long [] inv = new long[200001];
        long lastinv = 1;
        long base = fact[fact.length-1];
        long pr = p-2; 
        while (pr>0) {
            if ((pr&1)==1) {
                lastinv = (lastinv * base) % p;
            }
            base = (base*base)%p;
            pr>>=1;
        }
        inv[inv.length-1] = lastinv;
        for (int i=inv.length-2;i>=0;i--) {
            inv[i] = (inv[i+1]*(i+1))%p;
        }
        long [] p2 = new long[200001];
        p2[0] = 1;
        for (int i=1;i<p2.length;i++) {
            p2[i] = (p2[i-1]*2)%p;
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        if (N==2) {
            pw.println(0); pw.close(); return;
        }
        //Ans = M choose N-1 times 2^(N-3) times N-2
        long ans = ((fact[M]*inv[N-1])%p)*(inv[M-N+1])%p;
        ans = (ans*(N-2))%p; ans=(ans*p2[N-3])%p;
        pw.println(ans);
        pw.close();
        br.close();
    }
}