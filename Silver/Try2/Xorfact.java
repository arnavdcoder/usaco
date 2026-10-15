import java.util.*;
import java.io.*;

public class Xorfact {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int tog = T;
        StringTokenizer st;
        while (T-->0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            if (T+125==tog) System.out.println(N+" "+K);
            long a = 0;
            long b = 0;
            boolean second, first = second = false;
            char[] bin = Integer.toBinaryString(N).toCharArray();
            for (int k=0;k<bin.length;k++) {
                int i = bin[k]-48;
                if (i==0 && !second) continue;
                if (i==1 && !first) {
                    first = true;
                    a+=pow2(bin.length-1-k);
                } else if (i==1) {
                    second = true;
                    b+=pow2(bin.length-1-k);
                } else {
                    a+=pow2(bin.length-1-k);
                    b+=pow2(bin.length-1-k);
                }
            }
            StringBuilder ans = new StringBuilder();
            for (int i=0;i<K-2;i++) ans.append(N+" ");
            if ((K&1)==1) ans.append(N+" "+N);
            else ans.append(a+" "+b);
            if (K==1) {
                ans.delete(0, 2);
            }
            pw.println(ans);
        }
        pw.close();
    }
    public static long pow2(int i) {
        long ans = 1;
        for (int k=0;k<i;k++) ans*=2;
        return ans;
    }
}