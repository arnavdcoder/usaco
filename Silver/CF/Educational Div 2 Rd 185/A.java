import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [][] adj = new int[][] {{1, 0},{-1, 0},{0, 1},{0, -1}};
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            int [][] arr = new int[N][N];
            for (int i=0;i<N;i++)
                for (int j=0;j<N;j++)
                    arr[i][j] = i*N+j+1;
            int ans = 0;
            for (int i=0;i<N;i++) {
                for (int j=0;j<N;j++) {
                    int temp = arr[i][j];
                    for (int k=0;k<4;k++) {
                        if (i+adj[k][0]>=0 && i+adj[k][0]<N && j+adj[k][1]>=0 && j+adj[k][1]<N)
                            temp+=arr[i+adj[k][0]][j+adj[k][1]];
                    }
                    ans = Math.max(ans, temp);
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}