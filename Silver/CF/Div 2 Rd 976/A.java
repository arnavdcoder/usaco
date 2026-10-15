import java.util.*;
import java.io.*;
//import java.lang.Math;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        //st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long N = Long.parseLong(st.nextToken());
            long K = Long.parseLong(st.nextToken());
            long num = 1;
            long ans = 0;
            while (N>0) {
                num = 1;
                if (K!=1) while (num*K<=N) {num*=K;}
                //if (num!=1) num/=K;
                long x = N/num;
                ans+=x;
                N-=num*x;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}