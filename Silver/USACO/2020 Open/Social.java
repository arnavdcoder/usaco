import java.util.*;
import java.io.*;

public class Social {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("socdist.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //pw = new PrintWriter(new FileWriter("socdist.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        ArrayList<Long> Arr = new ArrayList<Long>();
        long last = 0;
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            Arr.add(Long.parseLong(st.nextToken()));
            last = Long.parseLong(st.nextToken());
            Arr.add(last);
        }
        br.close();
        Collections.sort(Arr);
        //pw.println(f(Arr, 2, N, M));
        pw.println(bs(Arr, last-Arr.get(0), N, M));
        pw.close();
    }
    public static boolean f(ArrayList<Long> Arr, long D, int N, int M) {
        long pos = Arr.get(0);
        int index=0;
        for (int i=0;i<N-1;i++) {
            while (index<(2*M) && Arr.get(index)<(pos+D)) {
                index++;
            }
            if (index>=(2*M)) {return false;}
            if (index%2==0) {pos=Arr.get(index);}
            else {pos+=D;}
        }
        return true;
    }
    public static long bs(ArrayList<Long> Arr, long maxVal, int N, int M) {
        long lo = 1;
        long hi = maxVal;
        while (lo < hi) {
            long mid = lo + (hi - lo + 1)/2;
            if (f(Arr, mid, N, M)) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
}