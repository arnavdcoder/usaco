import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        long[] arr;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            arr = new long[N];
            st = new StringTokenizer(br.readLine());
            long sum = 0;
            long g0 = 0;
            for (int i=0;i<N;i++) {
                arr[i] = Long.parseLong(st.nextToken());
                sum+=arr[i];
                if (arr[i]>0) g0++;
            }
            long ans = g0;
            long op = sum-g0+1;
            if (op<N) {
                ans-=(N-op);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}