import java.util.*;
import java.io.*;

public class Brigade {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("buckets.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("buckets.out"));
        StringTokenizer st;
        char [][] Map = new char[10][10];
        int Bx=0, By=0, Rx=0, Ry=0, Lx=0, Ly=0;
        for (int i=0;i<10;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<10;j++) {
                Map[i][j] = S.charAt(j);
                //System.out.println(Map[i][j]);
                if (Map[i][j]=='R') {Rx=i;Ry=j;}
                else if (Map[i][j]=='B') {Bx=i;By=j;}
                else if (Map[i][j]=='L') {Lx=i;Ly=j;}
            }
        }
        br.close();
        int ans = 0;
        if (Lx!=Bx && Ly!=By) {ans = Math.abs(Lx-Bx) + Math.abs(Ly-By) - 1;}
        else {
            if (Bx==Lx) {
                if (Rx==Bx && ((Ry < By && Ry > Ly) || (Ry > By && Ry < Ly))) {ans = Math.abs(Ly - By) + 1;}
                else {ans = Math.abs(Ly-By) - 1;}
            } else {
                if (Ry==By && ((Rx < Bx && Rx > Lx) || (Rx > Bx && Rx < Lx))) {ans = Math.abs(Lx - Bx) + 1;}
                else {ans = Math.abs(Lx-Bx) - 1;}
            }
        }
        pw.println(ans);
        pw.close();
    }
}