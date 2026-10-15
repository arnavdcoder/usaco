import java.util.*;
import java.io.*;

public class Prac2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer stA = new StringTokenizer(br.readLine());
        StringTokenizer stB = new StringTokenizer(br.readLine());
        long [] a = new long[N];
        long [] b = new long[N];
        for (int i=N-1;i>=0;i--) {
            a[i] = Long.parseLong(stA.nextToken());
            b[i] = Long.parseLong(stB.nextToken());
        }
        br.close();
        long minSum = 0;
        for (int i=0;i<N;i++) {
            if (b[i]<=a[i]) {
                minSum+=b[i];
            } else {
                if (minSum+a[i]<b[i]) {
                    minSum*=2;
                    minSum+=a[i];
                } else {
                    minSum+=b[i];
                }
            }
        }
        pw.println(minSum);
        pw.close();
    }
}
