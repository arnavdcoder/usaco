import java.util.*;
import java.io.*;

public class Angry {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("angry.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("angry.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        long [] Arr = new long[N];
        for (int i=0;i<N;i++) {Arr[i] = Long.parseLong(br.readLine());}
        Arrays.sort(Arr);
        br.close();
        pw.println(bs(Arr[N-1], Arr, K));
        pw.close();
    }
    public static boolean f(long [] Arr, long power, int K) {
        ArrayList<Long> Detoned = new ArrayList<Long>();
        int index = 0;
        int usedCows = 0;
        while(usedCows<K && index<Arr.length) {
            usedCows++;
            long pos = Arr[index] + power;
            while (Math.abs(pos-Arr[index])<=power) {
                Detoned.add(Arr[index]);
                index++; if (index==Arr.length) {break;}
            }
            
        }
        if (Detoned.size()<Arr.length) {return false;}
        else {return true;}
    }
    public static long bs(long max, long [] Arr, int K) {
        long lo = 1;
        long hi = max;
        while (lo < hi) {
            long mid = lo + (hi - lo)/2;
            if (f(Arr, mid, K)) {
                hi = mid;
            } else {
                lo = mid+1;
            }
        }
        return lo;
    }
}