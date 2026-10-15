import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int [] Arr = new int[N];
            for (int i=1;i<N+1;i++) Arr[i-1] = i;
            if (K%2==0 && K<2*N) {
                pw.println("yes");
                for (int j=0;j<K/2;j++) {
                    String S1 = "";
                    String S2 = "";
                    for (int i=0;i<N;i++) {
                        S1+=Arr[(i+j)%N] + " ";
                        S2+=Arr[N-(i+j)%N-1] + " ";
                    }
                    pw.println(S1);
                    pw.println(S2);
                }
            } else if (K%N==0) {
                pw.println("yes");
                int rem = K;
                for (int i=0;i<N;i++) {
                    String S1 = "";
                    for (int j=0;j<N;j++) {
                        S1+=Arr[(i+j)%N] + " ";
                    }
                    pw.println(S1);
                }
            } else pw.println("no");
        }
        pw.close();
        br.close();
    }
}