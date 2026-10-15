import java.io.*;
import java.util.*;

public class Three {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        char [][] Arr = new char[N][M];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<M;j++) {
                Arr[i][j] = S.charAt(j);
            }
        }
        br.close();
        int ans = 0;
        for (int i=0;i<M;i++) {
            for (int j=0;j<N-2;j++) {
                if (Arr[j][i]=='C' && Arr[j+1][i]=='G' && Arr[j+2][i]=='C') {
                    Arr[j+1][i]='.';ans++;
                }
            }
        }
        for (int i=0;i<M-2;i++) {
            for (int j=0;j<N;j++) {
                if (Arr[j][i]=='C' && Arr[j][i+1]=='G' && Arr[j][i+2]=='C') {
                    Arr[j][i+1]='.';ans++;
                }
            }
        }
        for (int i=0;i<M-1;i++) {
            for (int j=0;j<N-1;j++) {
                if (Arr[j][i]=='C' && Arr[j+1][i+1]=='C') {
                    if (Arr[j][i+1]=='G') {Arr[j][i+1]='.';ans++;}
                    else if (Arr[j+1][i]=='G') {Arr[j+1][i]='.';ans++;}
                } else if (Arr[j+1][i]=='C' && Arr[j][i+1]=='C') {
                    if (Arr[j][i]=='G') {Arr[j][i]='.';ans++;}
                    else if (Arr[j+1][i+1]=='G') {Arr[j+1][i+1]='.';ans++;}
                }
            }
        }
        pw.println(ans);
        pw.close();
    }
}