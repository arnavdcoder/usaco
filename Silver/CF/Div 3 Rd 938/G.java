import java.util.*;
import java.io.*;
import java.lang.Math;
import java.math.BigInteger;

public class G {
    public static int gcd(int a, int b) { return b==0 ? a : gcd(b, a%b); }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [][] input;
        TreeSet<Integer> facs;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            input = new int[N][M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                for (int j=0;j<M;j++) {
                    input[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            facs = facs(gcd(input[0][0], input[N-1][M-1]));
            boolean found  = false;
            Queue<Pair> q = new LinkedList<Pair>();
            int ans = 1;
            while (!found) {
                int factor = facs.pollLast();
                if (factor==1) break;
                boolean [][] v = new boolean[N][M];
                q.add(new Pair(0, 0));
                v[0][0] = true;
                while (q.size()>0 && !v[N-1][M-1]) {
                    Pair c = q.poll();
                    if (c.a<N-1 && input[c.a+1][c.b]%factor==0) {
                        q.add(new Pair(c.a+1, c.b));
                        v[c.a+1][c.b] = true;
                    }
                    if (c.b<M-1 && input[c.a][c.b+1]%factor==0) {
                        q.add(new Pair(c.a, c.b+1));
                        v[c.a][c.b+1] = true;
                    }
                }
                if (v[N-1][M-1]) {found = true;ans = factor;}
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static TreeSet<Integer> facs(int n) {
        TreeSet<Integer> factors = new TreeSet<Integer>();
        int step = n % 2 == 0 ? 1 : 2;
        for (int i = 1; i <= Math.sqrt(n); i += step) {
            if (n % i == 0) {
                factors.add(i);
                factors.add(n / i);
            }
        }
        return factors;
    }
}
class Pair {
    int a, b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
}