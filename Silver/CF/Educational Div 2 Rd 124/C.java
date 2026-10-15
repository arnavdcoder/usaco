import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st1, st2;
        int [] a, b;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            a = new int[N];
            b = new int [N];
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st1.nextToken());
                b[i] = Integer.parseInt(st2.nextToken());
            }
            int baf = 0, bal = N-1, bbf = 0, bbl = N-1;
            for (int i=0;i<N;i++) {
                if (Math.abs(a[0]-b[i])<Math.abs(a[0]-b[baf])) baf = i;
                if (Math.abs(a[N-1]-b[i])<Math.abs(a[N-1]-b[bal])) bal = i;
                if (Math.abs(b[0]-a[i])<Math.abs(b[0]-a[bbf])) bbf = i;
                if (Math.abs(b[N-1]-a[i])<Math.abs(b[N-1]-a[bbl])) bbl = i;
            }
            long ans = Long.MAX_VALUE;
            ArrayList<Pair> arr = new ArrayList<Pair>();
            for (int i=0;i<3;i++) {
                for (int j=0;j<3;j++) {
                    for (int k=0;k<3;k++) {
                        for (int l=0;l<3;l++) {
                            if (i==0) arr.add(new Pair(0, 0));
                            if (i==1) arr.add(new Pair(0, baf));
                            if (i==2) arr.add(new Pair(0, N-1));
                            if (j==0) arr.add(new Pair(N-1, 0));
                            if (j==1) arr.add(new Pair(N-1, bal));
                            if (j==2) arr.add(new Pair(N-1, N-1));
                            if (k==0) arr.add(new Pair(0, 0));
                            if (k==1) arr.add(new Pair(bbf, 0));
                            if (k==2) arr.add(new Pair(N-1, 0));
                            if (l==0) arr.add(new Pair(0, N-1));
                            if (l==1) arr.add(new Pair(bbl, N-1));
                            if (l==2) arr.add(new Pair(N-1, N-1));
                            Collections.sort(arr);
                            for (int m=0;m<arr.size()-1;m++) {
                                if (arr.get(m).equals(arr.get(m+1))) arr.remove(m);
                            }
                            long anow = 0;
                            for (Pair p : arr) {
                                anow+=Math.abs((long)a[p.a]-b[p.b]);
                            }
                            ans = Math.min(anow, ans);
                            arr.clear();
                        }
                    }
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Pair implements Comparable<Pair> {
    int a, b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
    public boolean equals(Pair p) {
        return a==p.a && b==p.b;
    }
    public int compareTo(Pair p) {
        if (a!=p.a) return Integer.compare(a, p.a);
        else return Integer.compare(b, p.b);
    }
}