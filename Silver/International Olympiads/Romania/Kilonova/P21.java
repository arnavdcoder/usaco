import java.util.*;
import java.io.*;
import java.math.*;

public class P21 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        long N = Long.parseLong(st.nextToken());
        long M = Long.parseLong(st.nextToken());
        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());
        long K = Long.parseLong(st.nextToken());
        //System.out.println(f(N, M, A, B, K, 474080330));
        long ans = 0;
        long lo = 1;
        long hi = Math.max(A-1, N-A)+Math.max(B-1, M-B);
        while (lo<=hi) {
            long mid = (lo+hi)/2;
            if (f(N, M, A, B, K, mid-1)>=K) {
                ans = mid;
                lo = mid+1;
            } else hi = mid-1;
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static long f(long N, long M, long A, long B, long K, long d) {
        ArrayList<Point> p = new ArrayList<Point>();
        if (d>A-1) {
            long rem = d - (A-1);
            p.add(new Point(-A+1, Math.min(rem, M-B)));
            p.add(new Point(-A+1, Math.max(-rem, -B+1)));
        } else p.add(new Point(-d, 0));
        if (d>N-A) {
            long rem = d - (N-A);
            p.add(new Point(N-A, Math.min(rem, M-B)));
            p.add(new Point(N-A, Math.max(-rem, -B+1)));
        } else p.add(new Point(d, 0));
        if (d>B-1) {
            long rem = d - (B-1);
            p.add(new Point(Math.max(-rem, -A+1), -B+1));
            p.add(new Point(Math.min(rem, N-A), -B+1));
        } else p.add(new Point(0, -d));
        if (d>M-B) {
            long rem = d - (M-B);
            p.add(new Point(Math.max(-rem, -A+1), M-B));
            p.add(new Point(Math.min(rem, N-A), M-B));
        } else p.add(new Point(0, d));
        Collections.sort(p);
        for (int i=0;i<p.size()-1;i++) {
            if (p.get(i).equals(p.get(i+1))) p.remove(i);
        }
        ArrayList<Point> o = new ArrayList<Point>();
        Point c = p.remove(0);
        o.add(c);
        for (int i=0;i<p.size();i++) {
            if (p.get(i).x>c.x && p.get(i).y<=c.y) {
                o.add(p.remove(i));i--;
            }
        }
        if (p.size()>1 && p.get(p.size()-2).y<0 && p.get(p.size()-1).y>0) o.add(p.remove(p.size()-2));
        for (int i=p.size()-1;i>-1;i--) {
            o.add(p.remove(i));
        }
        //for (Point x : o) System.out.println(x.toString());
        long area = 0;
        long border = 0;
        for (int i=0;i<o.size()-1;i++) {
            area+=o.get(i).x*o.get(i+1).y;
            area-=o.get(i).y*o.get(i+1).x;
            if (o.get(i).x==o.get(i+1).x) border+=Math.abs(o.get(i).y-o.get(i+1).y);
            else if (o.get(i).y==o.get(i+1).y) border+=Math.abs(o.get(i).x-o.get(i+1).x);
            else border+=gcd(Math.abs(o.get(i).y-o.get(i+1).y), Math.abs(o.get(i).x-o.get(i+1).x));
        }
        area+=o.get(o.size()-1).x*o.get(0).y;
        area-=o.get(o.size()-1).y*o.get(0).x;
        if (o.get(o.size()-1).x==o.get(0).x) border+=Math.abs(o.get(o.size()-1).y-o.get(0).y);
        else if (o.get(o.size()-1).y==o.get(0).y) border+=Math.abs(o.get(o.size()-1).x-o.get(0).x);
        else border+=gcd(Math.abs(o.get(o.size()-1).y-o.get(0).y), Math.abs(o.get(o.size()-1).x-o.get(0).x));
        return N*M-((Math.abs(area)+border)/2+1);
    }
    public static long gcd(long a, long b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }
}
class Point implements Comparable<Point> {
    long x, y;
    public Point(long a, long b) {
        x = a;
        y = b;
    }
    public int compareTo(Point p) {
        if (x!=p.x) return Long.compare(x, p.x);
        else return Long.compare(y, p.y);
    }
    public boolean equals(Point p) {
        return x==p.x && y==p.y;
    }
    public long dist(Point p) {
        return Math.abs(p.x-x)+Math.abs(p.y-y);
    }
    public String toString() {
        return x+" "+y;
    }
}