import java.util.*;
import java.io.*;

public class Nusretgokce {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long m = Long.parseLong(st.nextToken());
        long [] arr = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++)
            arr[i] = Long.parseLong(st.nextToken());
        for (int i=1;i<=N-1;i++) {
            arr[i] = Math.max(arr[i], arr[i-1]-m);
        }
        //pw.println(Arrays.toString(arr));
        for (int i=N-2;i>=0;i--) {
            arr[i] = Math.max(arr[i], arr[i+1]-m);
        }
        //pw.println(Arrays.toString(arr));
        StringBuilder ans = new StringBuilder();
        ans.append(arr[0]);
        for (int i=1;i<N;i++) ans.append(" "+arr[i]);
        pw.println(ans);
        pw.close();
        br.close();
    }
}