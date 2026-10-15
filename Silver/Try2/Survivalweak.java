import java.util.*;
import java.io.*;

public class Survivalweak {
    static class Pair {
        int f, s; long sum;
        public Pair(int x, int y, long s) {
            f = x;
            this.s = y;
            sum = s;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] arr = new long[N]; long mod = (long)1e9+7;
        for (int i=0;i<N;i++) arr[i] = Long.parseLong(st.nextToken());
        Arrays.sort(arr);
        long ans = 0; 
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingLong(x->x.sum));
        for (int i=0;i<N-1;i++) {
            long min = arr[0]; ans = (ans+min*pow2(N-1-i, mod))%mod;
            for (int j=0;j<arr.length;j++) arr[j]-=min; 
            long[] nuevo = new long[N-i-1];
            int ind = 0;
            for (int j=0;j<N-1-i;j++) {
                pq.add(new Pair(j, j+1, arr[j]+arr[j+1]));
            }
            while (ind<nuevo.length) {
                Pair cur = pq.poll();
                nuevo[ind++] = arr[cur.f]+arr[cur.s];
                if (cur.s+1<arr.length) pq.add(new Pair(cur.f, cur.s+1, arr[cur.f]+arr[cur.s+1]));
            }
            pq.clear(); arr = nuevo;
        }
        ans = (ans+arr[0])%mod;
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static long pow2(int e, long mod) {
        long ans = 1;
        while (e-->0) {
            ans = ans*2;
            ans = ans%mod;
        }
        return ans;
    }
}
