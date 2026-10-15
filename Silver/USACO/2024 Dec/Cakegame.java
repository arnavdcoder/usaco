import java.util.*;
import java.io.*;

public class Cakegame {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        long [] Arr, Pref;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Arr = new long[N];
            Pref = new long[N+1];
            Pref[0] = 0;
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
                Pref[i+1] = Arr[i]+Pref[i];
            }
            long e = 0;
            for (int i=0;i+(N/2)+1<=N;i++) {
                e = Math.max(e, Pref[i]-Pref[0]+Pref[N]-Pref[i+(N/2)+1]);
            }
            long b = Pref[N]-e;
            pw.println(b + " " + e);
        }
        pw.close();
        br.close();
    }
}