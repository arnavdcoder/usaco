import java.util.*;
import java.io.*;

public class Convention {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("convention.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("convention.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        long [] Arr = new long[N];
        for (int i=0;i<N;i++) {Arr[i] = Long.parseLong(st.nextToken());}
        Arrays.sort(Arr);
        br.close();
        pw.println(bs(Arr[N-1]-Arr[0], Arr, C, M));
        pw.close();
    }
    public static boolean f(long [] Arr, long maxWaitTime, int C, int M) {
        int index = 0;
        ArrayList<Long> Ride = new ArrayList<Long>();
        int numbus = 0;
        while (index<Arr.length) {
            while (Ride.size()<C) {
                Ride.add(Arr[index]);
                if ((Ride.get(Ride.size()-1) - Ride.get(0))>maxWaitTime) {
                    Ride.remove(Ride.get(Ride.size()-1));
                    break;
                }
                index++;
                if (index==Arr.length) {break;}
            }
            numbus++;
            Ride.clear();
        }
        return numbus<=M;
    }
    public static long bs(long hypoMax, long [] Arr, int C, int M) {
        long lo = 0;
        long hi = hypoMax;
        while (lo < hi) {
            long mid = lo + (hi - lo)/2;
            if (f(Arr, mid, C, M)) {
                hi = mid;
            } else {
                lo = mid+1;
            }
        }
        return lo;
    }
}