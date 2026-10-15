import java.util.*;
import java.io.*;

public class Pacmen {
    static class Interval {
        int l, r, left, i, t;
        int reshaped;
        public Interval(int i, int t) {
            l = i-t;
            left = r = i;
            reshaped = 1;
            this.i = i;
            this.t = t;
        }
        public Interval reshape() {
            r = Math.max(t+2*left-i, (i+t+left)/2);
            l = left;
            reshaped = 0;
            return this;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        char[] arr = br.readLine().toCharArray();
        br.close();
        int men = 0;
        for (int i=0;i<N;i++) if (arr[i]=='P') men++;
        int lo = 0; int hi = 2*N;
        while (lo<hi) {
            int t = (lo+hi)/2;
            boolean pos = true;
            Interval[] pacmen = new Interval[men];
            int ind = 0;
            for (int i=0;i<N;i++) {
                if (arr[i]!='P') continue;
                pacmen[ind++] = new Interval(i, t);
            }
            ind = 0;
            PriorityQueue<Interval> pq = new PriorityQueue<>
                (Comparator.comparingInt(x -> x.left));
            for (int i=0;i<N;i++) {
                while (ind<men && pacmen[ind].l<=i) 
                    pq.add(pacmen[ind++]);
                if (arr[i]=='*') {
                    if (pq.isEmpty()) {
                        pos = false;
                    } else {
                        int curleft = pq.peek().left;
                        curleft = Math.min(curleft, i);
                        pq.peek().left = curleft;
                    }
                }
                    while (!pq.isEmpty() && pq.peek().r<=i) {
                    if (pq.peek().reshaped==0) pq.poll();
                    else pq.add(pq.poll().reshape());
                }
            }
            if (pos)
                hi = t;
            else lo = t+1;
        }
        pw.println(lo);
        pw.close();
    }
}