import java.util.*;
import java.io.*;

public class Smilominecraft {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int [][] arr = new int[N][M];
            ArrayList<Point> explosions = new ArrayList<>();
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                String s = st.nextToken();
                for (int j=0;j<M;j++) {
                    char c = s.charAt(j);
                    if (c=='g') arr[i][j] = 1;
                    if (c=='.') explosions.add(new Point(i, j));
                }
            }
            int [][] pref = new int[N+1][M+1];
            for (int i=1;i<N+1;i++)
                for (int j=1;j<M+1;j++)
                    pref[i][j] = pref[i][j-1]+pref[i-1][j]-pref[i-1][j-1]+arr[i-1][j-1];
            int min = Integer.MAX_VALUE;
            for (Point pos : explosions) {
                int x = pos.x;
                int y = pos.y;
                x++;y++;
                int smallx = Math.max(0, x-k);
                int bigx = Math.min(x+k-1, N);
                int smally = Math.max(0, y-k);
                int bigy = Math.min(M, y+k-1);
                min = Math.min(min, 
                    pref[bigx][bigy]+pref[smallx][smally]-pref[bigx][smally]-pref[smallx][bigy]);
            }
            pw.println(pref[N][M]-min);
        }
        pw.close();
    }
}
class Point {
    int x, y;
    public Point(int a, int b) {
        x = a;
        y = b;
    }
}