import java.util.*;
import java.io.*;

public class TargetPrac2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long X1 = Long.parseLong(st.nextToken());
            long [][] targets = new long[N][3];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                targets[i][1] = Long.parseLong(st.nextToken());
                targets[i][2] = Long.parseLong(st.nextToken());
                targets[i][0] = Long.parseLong(st.nextToken()); 
            }
            st = new StringTokenizer(br.readLine());
            long [] slopes = new long[4*N+1];
            for (int i=0;i<4*N;i++) {
                slopes[i] = Long.parseLong(st.nextToken());
            }
            Arrays.sort(slopes);
            int zi = Arrays.binarySearch(slopes, 0L);
            if (zi<N || 4*N-zi<N) {
                pw.println(-1);
                continue;
            }
            ArrayList<Point> neg = new ArrayList<>();
            ArrayList<Point> pos = new ArrayList<>();
            ArrayList<Long> rem = new ArrayList<>();
            for (int i=0;i<N;i++) {
                neg.add(new Point(targets[i][0], targets[i][2]));
                pos.add(new Point(targets[i][0], targets[i][1]));
                rem.add(targets[i][1]);
                rem.add(targets[i][2]);
            }
            Collections.sort(rem);
            for (int i=0;i<zi-N;i++) {
                neg.add(new Point(X1, rem.get(i)));
            }
            for (int i=zi-N;i<rem.size();i++) {
                pos.add(new Point(X1, rem.get(i)));
            }
            rem.clear();
            long lo = -(long)1e18;
            long hi = (long)1e18;
            while (lo<hi) {
                long b = (lo+hi)/2;
                Collections.sort(pos, (p1, p2)->Long.compare((p1.y-b)/p1.x, (p2.y-b)/p2.x));
                boolean works = true;
                for (int i=zi+1;i<slopes.length;i++) {
                    Point p = pos.get(i-zi-1);
                    if (slopes[i]>(p.y-b)/p.x) {
                        works = false;
                        break;
                    }
                }
                if (works) lo = b;
                else hi = b-1;
            }
            long min = lo;
            lo = -(long)1e18;
            hi = (long)1e18;
            while (lo<hi) {
                long b = (lo+hi)/2;
                Collections.sort(neg, (p1, p2)->Long.compare((p1.y-b)/p1.x, (p2.y-b)/p2.x));
                boolean works = true;
                for (int i=0;i<zi;i++) {
                    Point p = neg.get(i);
                    if (slopes[i]<(p.y-b)/p.x) {
                        works = false;
                        break;
                    }
                }
                if (works) hi = b;
                else lo = b+1;
            }
            long max = lo;
            pw.println(max-min);
        }
        pw.close();
        br.close();
    }
    static class Point {
        long x, y;
        public Point(long a, long b) {
            x = a; y = b;
        }
    }
}
