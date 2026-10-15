import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int even = 0;
            int odd = 0;
            int score = 0;
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (x%2==0)even++;
                else odd++;
            }
            score = even>0 ? odd+1 : odd-1;
            pw.println(score);
        }
        pw.close();
        br.close();
    }
}