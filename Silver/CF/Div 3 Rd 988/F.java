import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] enemies, healths;
        int N, M, K;
        StringTokenizer st, st1;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            enemies = new int[N];
            healths = new int[N];
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            int max = 0;
            for (int i=0;i<N;i++) {
                healths[i] = Integer.parseInt(st.nextToken());
                enemies[i] = Integer.parseInt(st1.nextToken());
                max = Math.max(max, healths[i]);
            }
            //System.out.println(max);
            pw.println(bs(enemies, healths, max, M, K));
        }
        pw.close();
        br.close();
    }
    public static int bs(int [] enemies, int [] healths, int max, int M, int K) {
        int lo = 1;
        int hi = max;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (f(enemies, healths, mid, M, K)) {
                hi = mid;
                //System.out.println(mid + " " + true);
            } else {
                lo = mid + 1;
                //System.out.println(mid + " " + false);
            }
        }
        if (!f(enemies, healths, max, M, K)) lo = -1;
        return lo;
    }
    public static boolean f(int [] enemies, int [] healths, int p, int M, int K) { 
        ArrayList<Pair> P = new ArrayList<Pair>();
        if (p==0) return false;
        int index = 0;
        for (int x : enemies) {
            int dist = M - (int)Math.ceil((double)healths[index]/p);
            if (dist<0) {index++;continue;}
            int left = x - dist;
            left = Math.max(left, 0);
            int right = x + dist;
            P.add(new Pair(left, 1));
            P.add(new Pair(right+1, -1));
            index++;
        }
        Collections.sort(P);
        int max = 0;
        int curr = 0;
        for (int i=0;i<P.size();i++) {
            curr +=P.get(i).b;
            max = Math.max(max, curr);
        }
        return max>=K;
    }
}
class Pair implements Comparable<Pair> {
    int a;
    int b;
    public Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public int compareTo(Pair o) {
        if (a!=o.a) return Integer.compare(a, o.a);
        else return Integer.compare(b, o.b);
    }
}