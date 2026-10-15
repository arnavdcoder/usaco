import java.util.*;
import java.io.*;

public class H1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int N, M;
        StringTokenizer st;
        Ele [][] Arr;
        ArrayList<Integer> sizes = new ArrayList<Integer>();
        for (int u=0;u<T;u++) {
            sizes.clear();
            sizes.add(0);
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            Arr = new Ele[N][M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                String S = st.nextToken();
                for (int j=0;j<M;j++) {
                    Arr[i][j] = new Ele(i, j, S.charAt(j));
                }
            }
            int currComp = 0;
            for (int i=0;i<N;i++) {
                for (int j=0;j<M;j++) {
                    if (Arr[i][j].v || Arr[i][j].c=='.') continue;
                    currComp++;
                    int size = 0;
                    Stack<Pair> dfs = new Stack<Pair>();
                    dfs.push(new Pair(i, j));
                    Arr[i][j].v = true;
                    while (dfs.size()>0) {
                        Pair p = dfs.pop();
                        Arr[p.x][p.y].comp = currComp;
                        size++;
                        if (p.x>0 && !Arr[p.x-1][p.y].v && Arr[p.x-1][p.y].c=='#') {
                            dfs.push(new Pair(p.x-1, p.y));
                            Arr[p.x-1][p.y].v = true;
                        }
                        if (p.y>0 && !Arr[p.x][p.y-1].v && Arr[p.x][p.y-1].c=='#') {
                            dfs.push(new Pair(p.x, p.y-1));
                            Arr[p.x][p.y-1].v = true;
                        }
                        if (p.x<N-1 && !Arr[p.x+1][p.y].v && Arr[p.x+1][p.y].c=='#') {
                            dfs.push(new Pair(p.x+1, p.y));
                            Arr[p.x+1][p.y].v = true;
                        }
                        if (p.y<M-1 && !Arr[p.x][p.y+1].v && Arr[p.x][p.y+1].c=='#') {
                            dfs.push(new Pair(p.x, p.y+1));
                            Arr[p.x][p.y+1].v = true;
                        }
                    }
                    sizes.add(size);
                }
            }
            int ans = 0;
            //Rows
            for (int i=0;i<N;i++) {
                HashSet<Integer> Comps = new HashSet<Integer>();
                int extra = 0;
                for (int j=0;j<M;j++) {
                    if (Arr[i][j].c=='#') {
                        Comps.add(Arr[i][j].comp);
                    } else {
                        if (i>0) Comps.add(Arr[i-1][j].comp);
                        if (i<N-1) Comps.add(Arr[i+1][j].comp);
                        extra++;
                    }
                }
                for (int x : Comps) {
                    extra+=sizes.get(x);
                }
                ans = Math.max(ans, extra);
            }
            //Columns
            for (int j=0;j<M;j++) {
                HashSet<Integer> Comps = new HashSet<Integer>();
                int extra = 0;
                for (int i=0;i<N;i++) {
                    if (Arr[i][j].c=='#') {
                        Comps.add(Arr[i][j].comp);
                    } else {
                        if (j>0) Comps.add(Arr[i][j-1].comp);
                        if (j<M-1) Comps.add(Arr[i][j+1].comp);
                        extra++;
                    }
                }
                for (int x : Comps) {
                    extra+=sizes.get(x);
                }
                ans = Math.max(ans, extra);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Ele {
    int comp;
    int x;
    int y;
    boolean v;
    char c;
    public Ele(int _x, int _y, char ch) {
        this.x = _x;
        this.y = _y;
        this.comp = 0;
        this.v = false;
        this.c = ch;
    }
}
class Pair {
    int x;
    int y;
    public Pair(int _x, int _y) {
        this.x = _x;
        this.y = _y;
    }
}