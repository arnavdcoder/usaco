import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        TreeSet<Long> ancs = new TreeSet<Long>();
        for (int i=0;i<T;i++) {
            st = new StringTokenizer(br.readLine());
            long N = Long.parseLong(st.nextToken());
            long X = Long.parseLong(st.nextToken());
            long K = Long.parseLong(st.nextToken());
            /*N = (long)(Math.random()*20)+1; //random
            X = (long)(Math.random()*N)+1;
            K = (long)(Math.random()*(N-1))+1;
            pw.println(N+" " + X + " " + K);*/
            long dup = X;
            while (dup>0) {
                ancs.add(dup);
                dup>>=1;
            }
            long ans = 0;
            long logb2x = logb2(X);
            while (!ancs.isEmpty()) {
                long z = ancs.pollFirst();
                long dist = logb2x-logb2(z);//dist between x and z
                if (dist>K) continue;
                if (dist==K) {
                    ans++;
                } else {
                    long rem = K-dist;
                    //if (rem>56) continue;
                    if (!ancs.contains(2*z)) {
                        long beg = Math.max(1, (2*z)*pow2(rem-1));
                        long end  = Math.min(N, (2*z+1)*pow2(rem-1)-1);
                        if (beg <= end) ans+=end-beg+1;
                    }
                    if (!ancs.contains(2*z+1)) {
                        long beg = Math.max(1, (2*z+1)*pow2(rem-1));
                        long end  = Math.min(N, (2*z+2)*pow2(rem-1)-1);
                        if (beg <= end) ans+=end-beg+1;
                    }
                }
            }
            pw.println(ans);
            ancs.clear();
        }
        //System.out.println(pow2(32));
        pw.close();
        br.close();
        
    }
    public static long logb2(long x) {
        long toReturn = 0;
        while (true) {
            x>>=1;
            if (x==0) break;
            toReturn++;
        }
        return toReturn;
    }
    public static long pow2(long x) {
        long toReturn = 1;
        for (int i=0;i<x;i++) toReturn<<=1;
        return toReturn;
    }
}