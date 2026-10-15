import java.util.*;
import java.io.*;

public class Acowdemia {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        int [] Arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(st.nextToken());
            Arr[i]*=-1;
        }
        Arrays.sort(Arr);
        for (int i=0;i<N;i++) Arr[i]*=-1;
        pw.println(bs(Arr, N, K, L));
        pw.close();
        br.close();
    }
    public static int bs(int [] Arr, int N, int K, int L) {
        int lo = 0;
        int hi = N;
        while (lo < hi) {
            int mid = (lo+hi+1)/2;
            if (f(Arr, N, K, L, mid)) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
    public static boolean f(int [] Arr, int N, int K, int L, int ans) {
        long max = (long)K*L;
        long toAdd = 0;
        boolean toReturn = true;
        for (int i=0;i<ans;i++) {
            if (Arr[i]>=ans) continue;
            if (ans-Arr[i]>K) {toReturn = false;break;}
            toAdd+=Math.min(ans-Arr[i], K);
        }
        return toAdd<=max && toReturn;
    }
}