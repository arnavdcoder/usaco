import java.util.*;
import java.io.*;

public class Sequencecontruction {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int kdup = k;
            long sum = 0;
            int pow = 0;
            TreeSet<Long> powers = new TreeSet<>();
            ArrayList<Long> integers = new ArrayList<>();
            while (kdup>0) {
                if (kdup%2==1) {
                    long x = pow2(pow2(pow))-1;
                    sum+=x;
                    integers.add(x);
                    powers.add(pow2(pow));
                }
                kdup/=2;
                pow++;
            }
            M-=sum;
            if (M<0 || M==1 && !powers.contains((long)1)) {
                pw.println(-1);
                continue;
            }
            if (M==1) {
                integers.set(0, (long)2);
                M--;
            }
            int ogsize = integers.size();
            pow = 0;
            while (M>0) {
                if (M%2==1) {
                    integers.add(pow2(pow));
                }
                M/=2;
                pow++;
            }
            if ((integers.size()-ogsize)%2==1) {
                long a = integers.remove(integers.size()-1);
                integers.add(a/2);
                integers.add(a/2);
            }
            pw.println(integers.size());
            StringBuilder ans = new StringBuilder(integers.get(0).toString());
            for (int i=1;i<integers.size();i++) {
                ans.append(" "+integers.get(i));
            }
            pw.println(ans);
        }
        pw.close();
    }
    public static long pow2(long p) {
        long ans = 1;
        for (int i=0;i<p;i++) {
            ans*=2;
        }
        return ans;
    }
}