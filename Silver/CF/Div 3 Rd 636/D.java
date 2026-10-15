import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int [] a = new int[N];
            int [] dif = new int[2*k+1];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            for (int i=0;i<N/2;i++) {
                int sum = a[i] + a[N-i-1];
                int f = a[i], s = a[N-i-1];
                TreeSet<Pair> points = new TreeSet<>();
                if (Math.min(f, s)!=1) points.add(new Pair(2, 2));
                if (Math.min(f, s)+1!=sum) points.add(new Pair(Math.min(f, s)+1, 1));
                points.add(new Pair(sum, 0));
                if (sum!=2*k) points.add(new Pair(sum+1, 1));
                if (Math.max(f, s)!=k) points.add(new Pair(Math.max(f, s)+k+1, 2));
                int slope = 0;
                while (points.size()>0) {
                    Pair p = points.pollFirst();
                    dif[p.a]+=p.b-slope;
                    slope = p.b;
                }
                //Special Points
                //2 - 2
                //Min(f, s)+1 - 1
                //f+s - 0
                //Max(f, s)+k - 1
                //2*k - 2
            }
            int ans = Integer.MAX_VALUE;
            for (int i=2;i<dif.length;i++) {
                dif[i] += dif[i-1];
                ans = Math.min(dif[i], ans);
            }
            pw.println(ans);
        }
        pw.close();
    }
}
class Pair implements Comparable<Pair> {
    int a, b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
    public boolean equals(Pair p) { return a==p.a && b==p.b; }
    public int compareTo(Pair p) { return Integer.compare(a, p.a);}
}