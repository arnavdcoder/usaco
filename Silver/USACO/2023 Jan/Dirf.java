import java.util.*;
import java.io.*;

public class Dirf {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] cv = new int[N];
        int [] ch = new int[N];
        int [][] a = new int[N+1][N+1];
        
        char [][] c = new char[N][N];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            cv[i] = Integer.parseInt(st.nextToken());
            for (int j=0;j<N;j++) {
                a[i][j]++;
                c[i][j] = S.charAt(j);
                if (c[i][j]=='R') a[i][j+1]+=a[i][j];
                else a[i+1][j]+=a[i][j];
            }
        }
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            ch[i] = Integer.parseInt(st.nextToken());
        }
        //for (int [] x : a) System.out.println(Arrays.toString(x));
        long ans = 0;
        for (int j=0;j<N;j++) {
            ans+=cv[j]*a[j][N];
            ans+=ch[j]*a[N][j];
        }
        pw.println(ans);
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken())-1;
            int y = Integer.parseInt(st.nextToken())-1;
            int xog = x;
            int yog = y;
            while (x<N && y<N) {
                if (c[x][y]=='R') {
                    a[x][y+1]-=a[xog][yog];
                    y++;
                } else {
                    a[x+1][y]-=a[xog][yog];
                    x++;
                }
            }
            if (c[xog][yog]=='R') c[xog][yog]='D';
            else c[xog][yog]='R';
            x = xog; y = yog;
            while (x<N && y<N) {
                if (c[x][y]=='R') {
                    a[x][y+1]+=a[xog][yog];
                    y++;
                } else {
                    a[x+1][y]+=a[xog][yog];
                    x++;
                }
            }
            ans = 0;
            for (int j=0;j<N;j++) {
                ans+=cv[j]*a[j][N];
                ans+=ch[j]*a[N][j];
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}