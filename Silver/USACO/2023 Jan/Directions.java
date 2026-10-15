import java.util.*;
import java.io.*;

public class Directions {
    public static void main(String[] args) throws IOException {
        Date init = new Date();
        BufferedReader br = new BufferedReader(new FileReader("Dir.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("Dir.out"));
        int N = Integer.parseInt(br.readLine());
        Node [][] Arr = new Node[N+1][N+1];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) {
                Arr[i][j] = new Node(i, j);
                if (S.charAt(j)=='R') Arr[i][j].r = true;
                else Arr[i][j].r = false;
                Arr[i][j].eat = 0;
            }
            Arr[i][N] = new Node(i, N);
            Arr[i][N].eat = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Arr[N][i] = new Node(N, i);
            Arr[N][i].eat = Integer.parseInt(st.nextToken());
        }
        Arr[N][N] = new Node(N, N);
        Queue<Pair> q = new LinkedList<Pair>();
        long ans = 0;
        for (int i=0;i<N;i++) {
            int visited = 0;
            if (Arr[i][N-1].r) q.add(new Pair(i, N-1));
            while (q.size()>0) {
                Pair c = q.poll();
                visited++;
                Arr[c.a][c.b].eat = Arr[i][N].eat;
                //if (Arr[i][N].eat==100) pw.println(c.a + " " + c.b);
                if (c.a>0 && !Arr[c.a-1][c.b].r) q.add(new Pair(c.a-1, c.b));
                if (c.b>0 && Arr[c.a][c.b-1].r) q.add(new Pair(c.a, c.b-1));
            }
            //pw.println(visited + " " + Arr[i][N].eat);
            ans+=(long)visited*Arr[i][N].eat;
            visited = 0;
            if (!Arr[N-1][i].r) q.add(new Pair(N-1, i));
            while (q.size()>0) {
                Pair c = q.poll();
                visited++;
                Arr[c.a][c.b].eat = Arr[N][i].eat;
                if (c.a>0 && !Arr[c.a-1][c.b].r) q.add(new Pair(c.a-1, c.b));
                if (c.b>0 && Arr[c.a][c.b-1].r) q.add(new Pair(c.a, c.b-1));
            }
            //pw.println(visited + " " + Arr[N][i].eat);
            ans+=(long)visited*Arr[N][i].eat;
        }
        Arr[0][0].ppl = 1;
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
                ans+=(Arr[x][y+1].eat-Arr[x][y].eat);
                Arr[x][y].eat = Arr[x][y+1].eat;
            }
            else {
                ans+=(Arr[x+1][y].eat-Arr[x][y].eat);
                Arr[x][y].eat = Arr[x+1][y].eat;
            }
            q.add(new Pair(x, y));
            while (q.size()>0) {
                Pair c = q.poll();
                ans+=(Arr[x][y].eat-Arr[c.a][c.b].eat);
                Arr[c.a][c.b].eat = Arr[x][y].eat;
                if (c.a>0 && !Arr[c.a-1][c.b].r) q.add(new Pair(c.a-1, c.b));
                if (c.b>0 && Arr[c.a][c.b-1].r) q.add(new Pair(c.a, c.b-1));
            }
            pw.println(ans);
        }
        Date fin = new Date();
        System.out.println(init);
        System.out.println(fin);
        pw.close();
        br.close();
        boolean same = true;
        BufferedReader br1 = new BufferedReader(new FileReader("Dirans.out"));
        BufferedReader br2 = new BufferedReader(new FileReader("Dir.out"));
        for (int i=0;i<Q+1;i++) {
            if (Long.parseLong(br1.readLine())!=Long.parseLong(br2.readLine())) {same = false;break;}
        }
        System.out.println("Answer is " + same);
        br1.close();
        br2.close();
    }
}
class Node {
    int eat;
    int x;
    int y;
    boolean r;
    int ppl;
    public Node(int _x, int _y) {
        x = _x;
        y = _y;
        ppl = 0;
    }
    
}
class Pair {
    int a;
    int b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
}