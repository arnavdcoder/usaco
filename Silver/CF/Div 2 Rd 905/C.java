import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        HashSet<Integer> set = new HashSet<Integer>();
        int [] Arr;
        int [] Suf;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Arr = new int[N];
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            set.clear();
            Suf = new int[N+1];
            Suf[N] = 0;
            for (int i=N-1;i>=0;i--) {
                Suf[i] = Suf[i+1];
                if (set.add(Arr[i])) Suf[i]++;
            }
            set.clear();
            long ans = 0;
            for (int i=0;i<N;i++) {
                if (set.add(Arr[i])) ans+=Suf[i];
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}