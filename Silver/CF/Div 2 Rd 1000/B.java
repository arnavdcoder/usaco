import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N =Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            long [] one = new long[r];
            long [] two = new long[N-l+1];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (i<r) one[i] = x;
                if (i>=l-1) two[i-(l-1) ]=x;
            }
            Arrays.sort(one);
            Arrays.sort(two);
            long sum1 = 0;
            long sum2 =  0;
            for (int i=0;i<r-l+1;i++) {
                sum1+=one[i];
                sum2+=two[i];
            }
            pw.println(Math.min(sum1, sum2));
        }
        pw.close();
        br.close();
    }
}