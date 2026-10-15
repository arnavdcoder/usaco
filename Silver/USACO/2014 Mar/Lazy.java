import java.util.*;
import java.io.*;

public class Lazy {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("lazy.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("lazy.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [][] Prefix = new int [N+1][N+1];
        for (int i=0;i<N+1;i++) {
            Prefix[i][0] = 0;
            Prefix[0][i] = 0;
        }
        for (int i=1;i<N+1;i++) {
            st = new StringTokenizer(br.readLine());
            //pw.println();
            for (int j=1;j<N+1;j++) {
                Prefix[i][j] = Prefix[i-1][j] + Prefix[i][j-1] - Prefix[i-1][j-1] + Integer.parseInt(st.nextToken());
                //pw.print(Prefix[i][j]+" ");
            }
        }
        //pw.println();
        int ans = 0;
        //int ansx = 0, ansy = 0;
        for (int x=1;x<N+1;x++) {
            for (int y=1;y<N+1;y++) {
                int grass = 0;
                for (int i=1;i<N+1;i++) {
                    if (Math.abs(y-i)>K) {continue;}
                    int dist =K-Math.abs(y-i);
                    int beg = x-dist-1;
                    if (beg<0) {beg=0;}
                    int end = x+dist;
                    if (end>N) {end=N;}
                    grass+=Prefix[i][end] - Prefix[i-1][end] - Prefix[i][beg] + Prefix[i-1][beg];
                }
                ans = Math.max(ans, grass);
                //ansx = x;ansy = y;
            }
        }
        pw.println(ans);
        //pw.println(ansx + " " + ansy);
        pw.close();
        br.close();
    }
}