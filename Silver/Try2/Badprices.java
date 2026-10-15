import java.util.*;
import java.io.*;

public class Badprices {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int [] arr = new int[N];
            int [] sufmin = new int[N];
            for (int i=0;i<N;i++)
                arr[i] = Integer.parseInt(st.nextToken());
            int ans = 0;
            for (int i=N-1;i>=0;i--) {
                if (i!=N-1)
                    sufmin[i] = Math.min(arr[i], sufmin[i+1]);
                else
                    sufmin[i] = arr[i];
                if (sufmin[i]<arr[i])
                    ans++;
            }
            pw.println(ans);
        }
        pw.close();
    }
}
