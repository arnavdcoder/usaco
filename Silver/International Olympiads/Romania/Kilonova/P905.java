import java.util.*;
import java.io.*;

public class P905 {
    public static void main(String[] args) throws IOException  {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        long [] a = new long[N];
        for (int i=0;i<N;i++) {
            a[i] = Integer.parseInt(br.readLine());
        }
        long [] p = new long[N];
        p[0] = a[0];
        for (int i=1;i<N;i++) {
            p[i]+=p[i-1]+a[i];
        }
        long lo = 0;
        long hi = p[N-1];
        long ans = 0;
        while (lo<=hi) {
            long mid = (lo+hi)/2;
            if (f(a, mid, K)) {
                ans = mid;
                lo = mid+1;
            } else {
                hi = mid-1;
            }
        }
        PrintWriter pw = new PrintWriter(System.out);
        pw.println(ans);
        pw.print(f(a, ans, K, true));
        pw.close();
    }
    public static boolean f(long [] p, long min, int K) {
        ArrayList<Long> test = new ArrayList<>();
        long sum = 0;
        for (int i=0;i<p.length;i++) {
            sum+=p[i];
            if (sum>=min) { test.add(sum); sum = 0;}
        }
        return test.size()>=K;
    }
    public static String f(long [] p, long min, int K, boolean a) {
        ArrayList<Ans> print = new ArrayList<>();
        long sum = 0;
        int order = 0;
        int length = 0;
        for (int i=0;i<p.length;i++) {
            sum+=p[i];
            length++;
            if (sum>=min && print.size()<K) { 
                print.add(new Ans(sum, order, length)); 
                sum = 0; 
                order++;
                length = 0;
            } 
            if (print.size()==K) {
                print.get(print.size()-1).sum+=sum;
                print.get(print.size()-1).len+=length;
                length = 0;
                sum = 0;
            }
        }
        Collections.sort(print, new SComp());
        int sib = K;
        for (Ans b : print) {
            b.sib = sib;
            sib--;
        }
        Collections.sort(print, new OComp());
        String S = "";
        for (Ans b : print) {
            S+=b.sib+" "+b.len+"\n";
        }
        return S;
    }
    static class Ans {
        long sum;
        int order;
        int sib;
        int len;
        public Ans(long x, int o, int l) {
            sum = x;
            order = o;
            len = l;
        }
    }
    static class SComp implements Comparator<Ans> {
        public int compare(Ans f, Ans s) {
            return Long.compare(f.sum, s.sum);
        }
    }
    static class OComp implements Comparator<Ans> {
        public int compare(Ans f, Ans s) {
            return Integer.compare(f.order, s.order);
        }
    }
}