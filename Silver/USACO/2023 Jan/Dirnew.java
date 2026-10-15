import java.util.*;
import java.io.*;

public class Dirnew {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Cow [][] Arr = new Cow[N+1][N+1];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) {
                Arr[i][j] = new Cow(i, j);
                if (S.charAt(j)=='R') Arr[i][j].r = true;
                else Arr[i][j].r = false;
            }
            Arr[i][N] = new Cow(i, N);
            Arr[i][N].eat.x = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Arr[N][i] = new Cow(N, i);
            Arr[N][i].eat.x = Integer.parseInt(st.nextToken());
        }
        Arr[N][N] = new Cow(N, N);
        long ans = 0;
        for (int i=N-1;i>-1;i--) {
            for (int j=N-1;j>-1;j--) {
                if (Arr[i][j].r) Arr[i][j].eat = Arr[i][j+1].eat;
                else Arr[i][j].eat = Arr[i][j].eat = Arr[i+1][j].eat;
                ans+=Arr[i][j].eat.x;
            }
        }
        Arr[0][0].ppl = 0;
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (j>0 && Arr[i][j-1].r) Arr[i][j].ppl+=Arr[i][j-1].ppl;
                if (i>0 && !Arr[i-1][j].r) Arr[i][j].ppl+=Arr[i-1][j].ppl;
                Arr[i][j].ppl++;
            }
        }
        pw.println(ans);
        int Q = Integer.parseInt(br.readLine());
        for (int k=0;k<Q;k++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken())-1;
            int y = Integer.parseInt(st.nextToken())-1;
            Arr[x][y].r = !Arr[x][y].r;
            if (Arr[x][y].r) {
                int nuevo = Arr[x][y+1].eat.x;
                ans+=(long)(nuevo-Arr[x][y].eat.x)*Arr[x][y].ppl;
                Arr[x][y].eat = Arr[x][y+1].eat;
                Arr[x+1][y].ppl-=Arr[x][y].ppl;
                Arr[x][y+1].ppl+=Arr[x][y].ppl;
            }
            else {
                int nuevo = Arr[x+1][y].eat.x;
                ans+=(long)(nuevo-Arr[x][y].eat.x)*Arr[x][y].ppl;
                Arr[x][y].eat = Arr[x+1][y].eat;
                Arr[x+1][y].ppl+=Arr[x][y].ppl;
                Arr[x][y+1].ppl-=Arr[x][y].ppl;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Cow {
    Eat eat;
    int x;
    int y;
    boolean r;
    int ppl;
    public Cow(int _x, int _y) {
        x = _x;
        y = _y;
        ppl = 0;
        eat = new Eat(0);
    }
    
}
class Comb {
    int a;
    int b;
    public Comb(int x, int y) {
        a = x;
        b = y;
    }
}
class Eat {
    int x;
    public Eat(int _x) {
        x = _x;
    }
}