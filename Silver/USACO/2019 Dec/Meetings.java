import java.util.*;
import java.io.*;

public class Meetings {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br =new BufferedReader(new FileReader("meetings.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("meetings.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long L = Long.parseLong(st.nextToken());
        Cow [] cows = new Cow[N];
        long totWeight = 0;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            long weight = Long.parseLong(st.nextToken());
            long pos = Long.parseLong(st.nextToken());
            long vel = Long.parseLong(st.nextToken());
            cows[i] = new Cow(weight, pos, vel);
            totWeight+=cows[i].w;
        }
        br.close();
        Arrays.sort(cows);
        ArrayList<Arrival> arrivals = new ArrayList<>();
        Deque<Long> q = new ArrayDeque<>();
        for (int i=0;i<N;i++) {
            if (cows[i].zero) {
                if (q.isEmpty()) {
                    arrivals.add(new Arrival(cows[i].w, cows[i].x));
                } else {
                    arrivals.add(new Arrival(q.poll(), cows[i].x));
                    q.add(cows[i].w);
                }
            } else q.add(cows[i].w);
        }
        q.clear();
        for (int i=N-1;i>-1;i--) {
            if (cows[i].l) {
                if (q.isEmpty()) {
                    arrivals.add(new Arrival(cows[i].w, L-cows[i].x));
                } else {
                    arrivals.add(new Arrival(q.poll(), L-cows[i].x));
                    q.add(cows[i].w);
                }
            } else q.add(cows[i].w);
        }
        q.clear();
        Collections.sort(arrivals);
        long t = 0;
        long sum = 0;
        for (Arrival a : arrivals) {
            sum+=a.w;
            if (sum*2>=totWeight) {
                t = a.t;
                break;
            }
        }
        long ans =0;
        TreeSet<Long> active = new TreeSet<>();
        for (int i=0;i<N;i++) {
            while (!active.isEmpty() && cows[i].x-active.first()>2*t) active.pollFirst();
            if (cows[i].zero) {
                ans+=active.size();
            } else active.add(cows[i].x);
        }
        active.clear();
        for (int i=N-1;i>-1;i--) {
            while (!active.isEmpty() && active.last()-cows[i].x>2*t) active.pollLast();
            if (cows[i].l) {
                ans+=active.size();
            } else active.add(cows[i].x);
        }
        pw.println(ans/2);
        pw.close();
    }
}
class Arrival implements Comparable<Arrival> {
    long w, t;
    public Arrival(long a, long b) {
        w = a;
        t = b;
    }
    public int compareTo(Arrival a) {
        return Long.compare(t, a.t);
    }
    public String toString() {
        return w+" "+t;
    }
}
class Cow implements Comparable<Cow> {
    long w, x, d;
    boolean zero, l;
    public Cow(long a, long b, long c) {
        w = a;
        x = b;
        d = c;
        zero = d==-1;
        l = !zero;
    }
    public int compareTo(Cow c) {
        return Long.compare(x, c.x);
    }
}