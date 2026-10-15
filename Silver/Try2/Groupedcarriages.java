import java.util.*;
import java.io.*;

public class Groupedcarriages {
    static class Interval {
        static int N;
        int l, r;
        long v;
        public Interval(long p, int i, int d) {
            v = p;
            l = Math.max(0, i-d);
            r = Math.min(N-1, i+d);
        }
        public Interval copy() {
            Interval dup = new Interval(-1, -1, -1);
            dup.v = v;
            dup.l = l;
            dup.r = r;
            return dup;
        }
    }
    static class LSort implements Comparator<Interval> {
        public int compare(Interval a, Interval b) {
            if (a.l!=b.l) return Integer.compare(a.l, b.l);
            else return Integer.compare(a.r, b.r);
        }
    }
    static class RSort implements Comparator<Interval> {
        public int compare(Interval a, Interval b) {
            if (a.r!=b.r) return Integer.compare(a.r, b.r);
            else return Integer.compare(a.l, b.l);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine()); Interval.N = N;
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        Interval[] unused = new Interval[N];
        long hi = 0;
        for (int i=0;i<N;i++) {
            unused[i] =
                new Interval(
                    Long.parseLong(st1.nextToken()), 
                    i, Integer.parseInt(st2.nextToken())
                );
            hi = Math.max(hi, unused[i].v);
        }
        Arrays.sort(unused, new LSort());
        long lo = 0;
        while (lo<hi) {
            long mid = (lo+hi)/2;
            boolean works = result(unused, mid);
            if (works)
                hi = mid;
            else lo = mid+1;
        }
        pw.println(lo);
        pw.close();
        br.close();
    }
    public static boolean result(Interval[] unused, long maxppl) {
        int ind = 0; int N = Interval.N;
        PriorityQueue<Interval> using = new PriorityQueue<>(Comparator.comparingInt(x -> x.r));
        for (int i=0;i<N;i++) {
            while (ind<N && unused[ind].l<=i) {
                using.add(unused[ind++].copy());
            }
            long added = 0;
            while (added<maxppl && !using.isEmpty()) {
                if (added+using.peek().v<=maxppl) {
                    added+=using.poll().v;
                } else {
                    using.peek().v-=(maxppl-added);
                    added = maxppl;
                }
            }
            if (!using.isEmpty() && using.peek().r<=i) {
                return false;
            }
        }
        return true;
    }
}