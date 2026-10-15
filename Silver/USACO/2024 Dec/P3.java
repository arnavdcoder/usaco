import java.util.*;
import java.io.*;

public class P3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        Node [][] a = new Node[N][N];
        for (int i=0;i<N;i++) for (int j=0;j<N;j++) a[i][j] = new Node(i, j);
        Upd [] upds = new Upd[Q];
        for (int i=Q-1;i>=0;i--) {
            st = new StringTokenizer(br.readLine());
            upds[i] = new Upd(Integer.parseInt(st.nextToken())-1, Integer.parseInt(st.nextToken())-1, st.nextToken().charAt(0));
            a[upds[i].x][upds[i].y].c = upds[i].c;
        }
        ArrayList<Integer> toPrint = new ArrayList<>();
        int ans = 0;
        Queue<Pair> q = new LinkedList<Pair>();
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
            Pair p = q.poll();
            ans++;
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
        toPrint.add(Math.max(0, N*N-ans));
        for (int i=0;i<Q-1;i++) {
            a[upds[i].x][upds[i].y].c = '.';
            q.add(new Pair(upds[i].x, upds[i].y));
            boolean one = upds[i].x==0 || a[upds[i].x-1][upds[i].y].esc;
            boolean two = upds[i].x==N-1 || a[upds[i].x+1][upds[i].y].esc;
            boolean three = upds[i].y==0 || a[upds[i].x][upds[i].y-1].esc;
            boolean four = upds[i].y==N-1 || a[upds[i].x][upds[i].y+1].esc;
            if (!(one||two||three||four)) q.clear();
            else if (a[upds[i].x][upds[i].y].esc) q.clear();
            else a[upds[i].x][upds[i].y].esc = true;
            while (q.size()>0) {
                Pair p = q.poll();
                ans++;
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
            toPrint.add(Math.max(0, N*N-ans));
        }
        for (int i=toPrint.size()-1;i>=0;i--) {
            pw.println(toPrint.get(i));
        }
        pw.close();
        br.close();
    }
}
class Upd {
    int x, y;
    char c;
    public Upd(int x, int y, char c) {
        this.x = x;
        this.y = y;
        this.c = c;
    }
}
class Node {
    char c;
    int x;
    int y;
    boolean esc;
    public Node(int _x, int _y) {
        x = _x;
        y = _y;
        c = '.';
        esc = false;
    }
    public void reset() {
        esc = false;
    }
}
class Pair {
    int a, b;
    public Pair(int _a, int _b) {
        a = _a;
        b = _b;
    }
}