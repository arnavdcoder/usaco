import java.util.*;
import java.io.*;

public class Laser3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long u = Long.parseLong(st.nextToken());
        long [] arr = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++)
            arr[i] = Long.parseLong(st.nextToken());
        int right = 2;
        long minnum = -1;
        long minden = -1;
        int [] mintrip = new int[] {-1, -1, -1};
        for (int i=0;i<N-2;i++) {
            right = Math.max(right, i+2);
            while (right<N-1 && arr[right+1]<=arr[i]+u)
                right++;
            if (arr[right]-arr[i]>u) continue;
            long num = arr[i+1]-arr[i];
            long den = arr[right]-arr[i];
            if (minnum<0 || num*minden<=minnum*den) {
                minnum = num;
                minden = den;
                mintrip = new int[] {i, i+1, right};
            }
        }
        if (mintrip[0]==-1) pw.println(-1);
        else pw.println((double)(arr[mintrip[2]]-arr[mintrip[1]])/(arr[mintrip[2]]-arr[mintrip[0]]));
        pw.close();
        br.close();
    }
}