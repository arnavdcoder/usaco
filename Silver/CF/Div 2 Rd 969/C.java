import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int N, a, b, gcd;
        int [] Arr;
        int range, ans = 0;

        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            a = Integer.parseInt(st.nextToken());
            b = Integer.parseInt(st.nextToken());
            gcd = gcd(a, b);
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
                Arr[i]%=gcd;
            }
            Arrays.sort(Arr);
            ans = Arr[N-1] - Arr[0];
            int index = N-1;
            while (index>0) {
                Arr[index]-=gcd;
                ans = Math.min(ans, Arr[index-1]-Arr[index]);
                index--;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static int gcd(int a, int b) {
        if (a == 0) return b;
        return gcd(b % a, a);
    }
}