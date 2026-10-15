import java.util.*;
import java.io.*;

public class Cowdance {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("cowdance.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("cowdance.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Tmax = Integer.parseInt(st.nextToken());
        int [] Arr = new int[N];
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(br.readLine());
        }
        br.close();
        pw.println(bs(N, Arr, Tmax));
        pw.close();
    }
    public static boolean f(int K, int [] Arr, int T) {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        for (int u=0;u<K;u++) {pq.add(Arr[u]);}
        int index = K;
        int currTime = 0;
        while (index<Arr.length) {
            currTime = pq.poll();
            pq.add(Arr[index]+currTime);
            index++;
        }
        while (pq.size()>0) {currTime = pq.poll();}
        return currTime<=T;
    }
    public static int bs(int N, int [] Arr, int T) {
        int lo = 1;
        int hi = N;
        while (lo < hi) {
            int mid = lo + (hi - lo)/2;
            if (f(mid, Arr, T)) {
                hi = mid;
            } else {
                lo = mid+1;
            }
        }
        return lo;
    }
}