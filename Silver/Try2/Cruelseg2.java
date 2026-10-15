import java.util.*;
import java.io.*;

public class Cruelseg2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            long [][] arr = new long[N][2];
            long ans = 0;
            for (int i=0;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                arr[i][0] = Integer.parseInt(st.nextToken());
                arr[i][1] = Integer.parseInt(st.nextToken());
                ans+=arr[i][1]+(arr[i][1]-arr[i][0]);
            }
            Arrays.sort(arr, (a, b)->Long.compare(a[0]+a[1], b[0]+b[1]));
            if ((N&1)==1) {
                long sub = 0;
                for (int i=0;i<(N+1)/2;i++) {
                    sub+=(arr[i][0]+arr[i][1]);
                }
                long maxi = 0;
                for (int i=0;i<N;i++) {
                    int idx = Math.min((N-1)/2, i);
                    maxi=Math.max(maxi, ans-arr[i][1]-sub+arr[idx][0]+arr[idx][1]);
                }
                pw.println(maxi);
            } else {
                long sub = 0;
                for (int i=0;i<N/2;i++) {
                    sub+=(arr[i][0]+arr[i][1]);
                }
                pw.println(ans-sub);
            }
        }
        pw.close();
    }
}