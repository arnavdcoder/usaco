import java.util.*;
import java.io.*;

public class P1584 {
    static long mod = (long)10e9+7;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw =new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Point [] p = new Point[N];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int xi = Integer.parseInt(st.nextToken());
            int yi = Integer.parseInt(st.nextToken());
            p[i] = new Point(xi, yi);
        }
        Arrays.sort(p);
        long ans = 0;
        for (int i=0;i<N-1;i++) {
            //TreeSet<Long> y = new TreeSet<>();
            long highestLowerThan = Long.MIN_VALUE, lowestHigherThan = Long.MAX_VALUE;
            for (int j=i+1;j<N;j++) {
                boolean condition = true;
                if (highestLowerThan==Long.MIN_VALUE || lowestHigherThan==Long.MAX_VALUE) 
                    condition = false;
                if (condition) {
                    Point l;// = new Point(0, 0);
                    Point h;// = new Point(i, j);
                    if (p[i].y<p[j].y) {
                        l = p[i];
                        h = p[j];
                    } else {
                        l = p[j];
                        h = p[i];
                    }
                    if (highestLowerThan<l.y && lowestHigherThan>h.y) {
                        long toAdd=(p[j].x-p[i].x-1)*(lowestHigherThan-highestLowerThan-1);
                        ans+=Math.max(0, toAdd);
                    }
                    /*if (y.lower(h.y)!=null && y.higher(h.y)!=null && y.lower(h.y)<l.y) {
                        long toAdd=(p[j].x-p[i].x-1)*(y.higher(h.y)-y.lower(h.y)-1);
                        ans+=Math.max(0, toAdd);
                    }*/
                }
                if (p[j].y<p[i].y) highestLowerThan = Math.max(highestLowerThan, p[j].y);
                else lowestHigherThan = Math.min(lowestHigherThan, p[j].y);
                /*if (y.size()<2) y.add(p[j].y);
                else if (p[j].y<y.first()) {
                    y.pollFirst();
                    y.add(p[j].y);
                } else if (p[j].y>y.last()) {
                    y.pollLast();
                    y.add(p[j].y);
                }*/
            }
        }
        pw.println(ans%mod);
        pw.close();
    }
    static class Point implements Comparable<Point> {
        long x, y;
        public Point(int a, int b) {
            x = a;
            y = b;
        }
        public int compareTo(Point p) {
            return Long.compare(x, p.x);
        }
    }
}