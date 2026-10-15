import java.util.*;
import java.io.*;

public class P2509 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("acoperire.in"));
        //br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw ;//= new PrintWriter(new FileWriter("acoperire.out"));
        pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Int [] a = new Int[N];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            double x = Double.parseDouble(st.nextToken());
            double y = Double.parseDouble(st.nextToken());
            a[i] = new Int(x, y);
        }
        Arrays.sort(a);
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            int x = Integer.parseInt(br.readLine());
            double ans = bs(x, N, a);
            ArrayList<Int> ints = new ArrayList<>();
            f(x, N, ans, a, ints);
            if ((int)ans==ans) pw.println((int)ans);
            else pw.println(ans);
            pw.println(ints.size());
            for (int b=0;b<ints.size();b++) {
                double one = ints.get(ints.size()-1-b).b;
                double two = ints.get(ints.size()-1-b).e;
                if ((int)one==one && (int)two==two) {
                    pw.println((int)one + " " + (int)two);
                } else if ((int)one==one) {
                    pw.println((int)one + " " + two);
                } else if ((int)two==two) {
                    pw.println(one + " " + (int)two);
                } else {
                    pw.println(one + " " + two);
                }
            }
        }
        pw.close();
        br.close();
    }
    public static boolean f(int K, int N, double len, Int [] a, ArrayList<Int> cov) {
        Int cur;
        for (int i=0;i<N;i++) {
            double req = (a[i].e - a[i].b)/2;
            double covered = 0;
            int ind = cov.size()-1;
            while (ind>=0 && cov.get(ind).b<=a[i].e) {
                covered = Math.max(covered, Math.max(0, Math.min(a[i].e, cov.get(ind).e)-Math.max(cov.get(ind).b, a[i].b)));
                ind--;
            }
            if (req>covered) {
                cur = new Int(a[i].b+req-len, a[i].b+req);
                cur.b = Math.max(cur.b, 0);
                cov.add(cur);
                covered = Math.max(0, Math.min(a[i].e, cur.e)-Math.max(cur.b, a[i].b));
                if (req>covered) return false;
            }
        }
        return cov.size()<=K;
    }
    public static double bs(int K, int N, Int [] a) {
        double lo = 0;
        double ans = 0;
        double hi = 5;
        while (lo<=hi) {
            double mid = Math.round(lo+hi)/2.0;
            //System.out.println(mid + " | hi: " + hi + " | lo: " + lo);
            ArrayList<Int> cov = new ArrayList<Int>();
            if (f(K, N, mid, a, cov)) {
                ans = mid;
                hi = mid-0.5;
            }
            else lo = mid+0.5;
        }
        return ans;
    }
}
class Int implements Comparable<Int> {
    double b, e;
    public Int(double beg, double end) {
        b = beg;
        e = end;
    }
    public int compareTo(Int o) {
        if (e!=o.e) return Double.compare(o.e, e);
        else return Double.compare(o.b, b);
    }
}