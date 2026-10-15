import java.util.*;
import java.io.*;

public class Moveback {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int [] arr, sufmin;
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            arr = new int[N];
            sufmin = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++)
                arr[i] = Integer.parseInt(st.nextToken());
            sufmin[N-1] = arr[N-1];
            for (int i=N-2;i>-1;i--)
                sufmin[i] = Math.min(arr[i], sufmin[i+1]);
            int smallest_post = Integer.MAX_VALUE;
            for (int i=0;i<N;i++) {
                if (sufmin[i]<arr[i] || smallest_post<arr[i]) {
                    arr[i]++;
                    smallest_post = Math.min(arr[i], smallest_post);
                }
            }
            Arrays.sort(arr);
            StringBuilder ans = new StringBuilder();
            ans.append(arr[0]);
            for (int i=1;i<N;i++)
                ans.append(" "+arr[i]);
            pw.println(ans);
        }
        pw.close();
    }
}