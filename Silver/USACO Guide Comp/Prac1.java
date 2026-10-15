import java.util.*;
import java.io.*;

public class Prac1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int N = Integer.parseInt(br.readLine());
        if (N<4) {
            pw.println(-1);
            pw.close();
            return;
        }
        long [] a = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) a[i] = Long.parseLong(st.nextToken());
        br.close();
        Arrays.sort(a);
        long ans = -1;
        long min1 = a[0];
        long max2 = a[N-1];
        int min2 = 1;
        int max1 = N-2;
        while ((a[max1]-min1!=max2-a[min2] || min2==max1)&& max1<N-1 && 0<min2) {
            if (a[max1]-min1<max2-a[min2]) {
                min2++;
            } else {
                max1--;
            }
        }
        if (a[max1]-min1==max2-a[min2] && min2!=max1) ans=a[max1]-min1;
        pw.println(ans);
        pw.close();
    }
}
