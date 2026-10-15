import java.util.*;
import java.io.*;

public class P1099 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        int x1 = Integer.parseInt(st.nextToken());
        int y1 = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int cz = Integer.parseInt(st.nextToken());
        int ct = Integer.parseInt(st.nextToken());
        int cp = Integer.parseInt(st.nextToken());
        int [][] pv = new int[N+2][N+2];
        int [][] ph = new int[N+2][N+2];
        int invalid = -1;
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int d = Integer.parseInt(st.nextToken());
            int [] pos = position(x1, y1, d, Integer.parseInt(st.nextToken()));
            int x2 = pos[0]; int y2 = pos[1];
            if (x2>N || y2>N || x2<1 || y2<1) {
                invalid = i+1;
                break;
            }
            if (x2<x1 || y2<y1) {
                int tx = x1;
                x1 = x2;
                x2 = tx;
                int ty = y1;
                y1 = y2;
                y2 = ty;
            }
            int [][] p = pv;
            if (d%2==1) p = ph;
            p[x1][y1]++;
            p[x2+1][y2+1]++;
            p[x2+1][y1]--;
            p[x1][y2+1]--;
            x1 = pos[0]; y1 = pos[1];
        }
        br.close();
        if (invalid!=-1) {
            pw.println("TRASEU INVALID");
            pw.println(invalid);
            pw.close();
            return;
        }
        pw.println("TRASEU VALID");
        for (int i=1;i<N+2;i++) {
            for (int j=1;j<N+2;j++) {
                pv[i][j] += pv[i-1][j] + pv[i][j-1] - pv[i-1][j-1];
                ph[i][j] += ph[i-1][j] + ph[i][j-1] - ph[i-1][j-1];
            }
        }
        long ans = 0;
        for (int i=1;i<N+1;i++) {
            for (int j=1;j<N+1;j++) {
                if (pv[i][j]==0 && ph[i][j]==0) continue;
                if (pv[i][j]==0 || ph[i][j]==0) {
                    ans+=cz;
                    continue;
                }
                int numZeros = 0;
                if (pv[i-1][j]==0) numZeros++;
                if (pv[i+1][j]==0) numZeros++;
                if (ph[i][j+1]==0) numZeros++;
                if (ph[i][j-1]==0) numZeros++;
                if (numZeros<1) ans+=cp;
                else if (numZeros<2) ans+=ct;
                else ans+=cz;
            }
        }
        pw.println(ans);
        pw.close();
    }
    public static int [] position(int x, int y, int d, int p) {
        int [] toReturn = {x, y};
        if (d==0) toReturn[0]-=p;
        else if (d==2) toReturn[0]+=p;
        else if (d==1) toReturn[1]+=p;
        else toReturn[1]-=p;
        return toReturn;
    }
}