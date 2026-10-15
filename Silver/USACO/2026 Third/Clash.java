import java.util.*;
import java.io.*;

public class Clash {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());
        int[][] arr = new int[N][2];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            arr[i][0] = 1;
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        int K = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<K;i++) {
            int ind = Integer.parseInt(st.nextToken())-1;
            arr[ind][0] = 0;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y)->{
            if (x[0]!=y[0]) {
                return Integer.compare(x[0], y[0]);
            } else {
                return Integer.compare(x[1], y[1]);
            }
        });
        for (int i=0;i<H;i++) {
            pq.add(arr[i]);
        }
        long[][] pref = new long[N-H+1][2];
        for (int i=0;i<N-H+1;i++) {
            int[] cur = pq.poll();
            if (i+H<N) pq.add(arr[i+H]);
            if (i!=0) {
                pref[i][0]=pref[i-1][0];
                pref[i][1]=pref[i-1][1];
            }
            pref[i][0]+=cur[1];
            if (cur[0]==0) pref[i][1]++;
        }
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            long t = Long.parseLong(br.readLine());
            long ans = (t/pref[pref.length-1][0])*pref[pref.length-1][1];
            long rem = t%pref[pref.length-1][0];
            int lo = 0; int hi = pref.length-1;
            while (lo<hi) {
                int mid = (lo+hi+1)/2 - 1;
                if (rem>=pref[mid][0]) {
                    lo = mid+1;
                } else hi = mid;
            }
            if (lo!=0) ans+=pref[lo-1][1];
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}