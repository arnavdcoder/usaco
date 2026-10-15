import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        Hurdle [] H;
        Pup [] P;
        int N, M, T = Integer.parseInt(br.readLine());
        long L;
        TreeMap<Long, Long> p = new TreeMap<Long, Long>();
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            p.clear();
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            L = Long.parseLong(st.nextToken());
            H = new Hurdle[N];
            P = new Pup[M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                H[i] = new Hurdle(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            }
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                P[i] = new Pup(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            }
            int index = 0;
            long currPow = 1;
            int ans = 0;
            for (int i=0;i<N;i++) {
                Hurdle ch = H[i];
                while (index<M && P[index].pos<ch.start) {
                    if (p.containsKey(P[index].val)) {
                        p.put(P[index].val, p.get(P[index].val)+1);
                    } else {
                        long one = 1;
                        p.put(P[index].val, one);
                    }
                    index++;
                }
                long needPow = ch.end - ch.start + 2;
                while (currPow<needPow && p.size()>0) {
                    currPow+=p.lastKey();
                    if (p.get(p.lastKey())>1) {
                        p.put(p.lastKey(), p.get(p.lastKey())-1);
                    } else {
                        p.pollLastEntry();
                    }
                    ans++;
                }
                if (currPow<needPow) {
                    ans = -1;
                    break;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Hurdle {
    long start;
    long end;
    public Hurdle(long s, long e) {
        this.start = s;
        this.end = e;
    }
}
class Pup implements Comparable<Pup>{
    long pos;
    long val;
    public Pup(long p, long v) {
        this.pos = p;
        this.val = v;
    }
    public int compareTo(Pup o) {
        return Long.compare(val, o.val);
    }
}