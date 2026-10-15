import java.util.*;
import java.io.*;

public class Conveyerbelt {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        Node [][] a = new Node[N][N];
        for (int i=0;i<N;i++) for (int j=0;j<N;j++) a[i][j] = new Node(i, j);
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken())-1;
            int y = Integer.parseInt(st.nextToken())-1;
            a[x][y].c = st.nextToken().charAt(0);
            if (i==0) {pw.println(0);continue;}
            Queue<Pair> q = new LinkedList<Pair>();
            int ans = 0;
            for (int j=0;j<N;j++) {
                if (a[0][j].c=='U' || a[0][j].c=='.' && !a[0][j].esc) {
                    q.add(new Pair(0, j));
                    a[0][j].esc = true;
                }
                if (a[N-1][j].c=='D' || a[N-1][j].c=='.' && !a[N-1][j].esc) {
                    q.add(new Pair(N-1, j));
                    a[N-1][j].esc = true;
                }
                if (a[j][0].c=='L' || a[j][0].c=='.' && !a[j][0].esc) {
                    q.add(new Pair(j, 0));
                    a[j][0].esc = true;
                }
                if (a[j][N-1].c=='R' || a[j][N-1].c=='.' && !a[j][N-1].esc) {
                    q.add(new Pair(j, N-1));
                    a[j][N-1].esc = true;
                }
            }
            while (q.size()>0) {
                Pair p = q.poll();ans++;
                //pw.println(p.a + " " + p.b);
                if (p.a>0 && (a[p.a-1][p.b].c=='D' || a[p.a-1][p.b].c=='.') && !a[p.a-1][p.b].esc) {
                    q.add(new Pair(p.a-1, p.b));
                    a[p.a-1][p.b].esc = true;
                } if (p.b>0 && (a[p.a][p.b-1].c=='R' || a[p.a][p.b-1].c=='.') && !a[p.a][p.b-1].esc) {
                    q.add(new Pair(p.a, p.b-1));
                    a[p.a][p.b-1].esc = true;
                } if (p.a<N-1 && (a[p.a+1][p.b].c=='U' || a[p.a+1][p.b].c=='.') && !a[p.a+1][p.b].esc) {
                    q.add(new Pair(p.a+1, p.b));
                    a[p.a+1][p.b].esc = true;
                } if (p.b<N-1 && (a[p.a][p.b+1].c=='L' || a[p.a][p.b+1].c=='.') && !a[p.a][p.b+1].esc) {
                    q.add(new Pair(p.a, p.b+1));
                    a[p.a][p.b+1].esc = true;
                }
            }
            pw.println(N*N-ans);
            for (int j=0;j<N;j++) for (int k=0;k<N;k++) a[j][k].reset();
        }
        pw.close();
        br.close();
    }
}
