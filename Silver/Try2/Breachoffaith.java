import java.util.*;
import java.io.*;

public class Breachoffaith {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            long [] b = new long[2*N];
            long [] arr = new long[2*N+1];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i=0;i<2*N;i++)
                b[i] = Long.parseLong(st.nextToken())*-1;
            Arrays.sort(b);
            for (int i=0;i<2*N;i++)
                b[i]*=-1;
            arr[0] = b[0];
            long remaining = 0;
            int ind = 1;
            for (int i=2;i<2*N+1;i+=2) {
                arr[i] = b[ind++];
                remaining -= arr[i];
            }
            for (int i=3;i<2*N+1;i+=2) {
                arr[i] = b[ind++];
                remaining+=arr[i];
            }
            arr[1] = arr[0]-remaining;
            StringBuilder ans = new StringBuilder();
            ans.append(arr[0]);
            for (int i=1;i<2*N+1;i++)
                ans.append(" "+arr[i]);
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}