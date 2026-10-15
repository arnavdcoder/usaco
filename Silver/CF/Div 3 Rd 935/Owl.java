import java.util.*;
import java.io.*;

public class Owl {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st= new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            long [] A = new long[N];
            long [] B = new long[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                A[i] = Long.parseLong(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                B[i] = Long.parseLong(st.nextToken());
            }
            long ans = 0;
            for (int i=N-1;i>(M-1);i--) {
                ans+=Math.min(A[i], B[i]);
            }
            long toAdd = Long.MAX_VALUE;
            long runningTotal=0;
            for (int i = M-1;i>=0;i--) {
                if (i!=(M-1)) {runningTotal+=B[i+1];}
                toAdd = Math.min(toAdd, A[i]+runningTotal);
            }
            ans+=toAdd;
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}