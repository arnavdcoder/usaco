import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        long [][] Arr;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            Arr = new long [N][M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                for (int j=0;j<M;j++) {
                    Arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            for (int i=0;i<N;i++) {                
                for (int j=0;j<M;j++) {
                    long maxn = 0;
                    if (i>0) {
                        maxn = Math.max(maxn, Arr[i-1][j]);
                    }
                    if (j>0) {
                        maxn = Math.max(maxn, Arr[i][j-1]);
                    }
                    if (i<N-1) {
                        maxn = Math.max(maxn, Arr[i+1][j]);
                    }
                    if (j<M-1) {
                        maxn = Math.max(maxn, Arr[i][j+1]);
                    }
                    if (maxn >= Arr[i][j]) continue;
                    else Arr[i][j] = maxn;
                }
            }
            for (int i=0;i<N;i++) {
                String S = "";
                for (int j=0;j<M;j++) {
                    S+= Arr[i][j] + " ";
                }
                pw.println(S);
            }
        }
        pw.close();
        br.close();
    }
}