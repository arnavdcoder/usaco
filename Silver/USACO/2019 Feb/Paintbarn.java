import java.util.*;
import java.io.*;

public class Paintbarn {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("paintbarn.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("paintbarn.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [][] Arr = new int [1002][1002];
        for (int i=0;i<1002;i++) {
            for (int j=0;j<1002;j++) {
                Arr[i][j] = 0;
            }
        }
        int [][] Prefix = Arr.clone();
        int x1, y1, x2, y2;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(st.nextToken())+1;
            y1 = Integer.parseInt(st.nextToken())+1;
            x2 = Integer.parseInt(st.nextToken())+1;
            y2 = Integer.parseInt(st.nextToken())+1;
            Arr[x1][y1]++;
            Arr[x1][y2]--;
            Arr[x2][y1]--;
            Arr[x2][y2]++;
        }
        int ans = 0;
        for (int i=1;i<1002;i++) {
            for (int j=1;j<1002;j++) {
                Prefix[i][j] = Prefix[i][j-1] + Prefix[i-1][j] - Prefix[i-1][j-1] + Arr[i][j];
                if (Prefix[i][j]==K) {ans++;}
            }
        }
        pw.println(ans);
        /* for (int i=0;i<12;i++) {
            pw.println();
            for (int j=0;j<12;j++) {
                pw.print(Prefix[i][j]+" ");
            }
        } */
        pw.close();
        br.close();
    }
}