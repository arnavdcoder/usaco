import java.util.*;
import java.io.*;

public class Mazetactoe {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        char [][] config = new char[3][3];
        HashMap<Integer, Pair> map = new HashMap<Integer, Pair>();
        map.put(0, new Pair(0, 0));
        map.put(1, new Pair(0, 1));
        map.put(2, new Pair(0, 2));
        map.put(3, new Pair(1, 0));
        map.put(4, new Pair(1, 1));
        map.put(5, new Pair(1, 2));
        map.put(6, new Pair(2, 0));
        map.put(7, new Pair(2, 1));
        map.put(8, new Pair(2, 2));
        StringTokenizer st;
        Node [][] arr = new Node[N][N];
        int startx = 0;
        int starty = 0;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) {
                arr[i][j] = new Node();
                arr[i][j].c = S.charAt(3*j);
                if (arr[i][j].c=='B') {
                    startx = i;
                    starty = j;
                }
                else if (arr[i][j].c!='#' && arr[i][j].c!='.') {
                    arr[i][j].x = (S.charAt(3*j+1)-'0')-1;
                    arr[i][j].y= (S.charAt(3*j+2)-'0')-1;
                }
            }
        }
        int ans = 0;
        for (int i=0;i<Math.pow(3, 9);i++) {
            int winx = -1;
            int winy = -1;
            genCon(i, config, map);
            if (!checkWin(config)) continue;
            boolean change = true;
            char [][] cc = new char[3][3];
            cc[0][0] = '.';cc[0][1] = '.';cc[0][2] = '.';cc[1][0] = '.';cc[1][1] = '.';cc[1][2] = '.';cc[2][0] = '.';cc[2][1] = '.';cc[2][2] = '.';
            ArrayList<Pair> pos = new ArrayList<Pair>();
            Queue<Pair> q = new LinkedList<Pair>();
            q.add(new Pair(startx, starty));
            set(arr);
            arr[startx][starty].v = true;
            while (q.size()>0 && change) {
                change = false;
                Pair p = q.poll();
                if (arr[p.a][p.b].c=='.' || arr[p.a][p.b].c=='B') {
                    change = true;
                    bfs(arr, p, q, N);
                } else {
                    change = true;
                    if (config[arr[p.a][p.b].x][arr[p.a][p.b].y]==arr[p.a][p.b].c) {
                        cc[arr[p.a][p.b].x][arr[p.a][p.b].y] = arr[p.a][p.b].c;
                        if (!checkWin(cc)) bfs(arr, p, q, N);
                        else {
                            winx = arr[p.a][p.b].x;
                            winy = arr[p.a][p.b].y;
                            boolean same = true;
                            for (int j=0;j<3;j++) {
                                for (int k=0;k<3;k++) {
                                    if (cc[j][k]!=config[j][k]) {same = false;break;}
                                }
                            }
                            if (same) break;
                        }
                    } else {
                        pos.add(p);
                        for (int j=0;j<pos.size();j++) {
                            Pair x = pos.get(j);
                            if (cc[arr[x.a][x.b].x][arr[x.a][x.b].y]!='.' && !(arr[x.a][x.b].x==winx && arr[x.a][x.b].y==winy)) {
                                change = true;
                                bfs(arr, x, q, N);
                                pos.remove(j);
                            }
                        }
                    }
                }
            }
            boolean same = true;
            for (int j=0;j<3;j++) {
                for (int k=0;k<3;k++) {
                    if (cc[j][k]!=config[j][k]) {same = false;break;}
                }
            }
            if (same) {
                ans++;
                //for (char [] c : cc) pw.println(Arrays.toString(c));
                //pw.println();
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static void bfs(Node [][] arr, Pair p, Queue<Pair> q, int N) {
        if (p.a>0 && !arr[p.a-1][p.b].v) {
            q.add(new Pair(p.a-1, p.b));
            arr[p.a-1][p.b].v = true;
        }
        if (p.b>0 && !arr[p.a][p.b-1].v) {
            q.add(new Pair(p.a, p.b-1));
            arr[p.a][p.b-1].v = true;
        }
        if (p.a<N-1 && !arr[p.a+1][p.b].v) {
            q.add(new Pair(p.a+1, p.b));
            arr[p.a+1][p.b].v = true;
        }
        if (p.b<N-1 && !arr[p.a][p.b+1].v) {
            q.add(new Pair(p.a, p.b+1));
            arr[p.a][p.b+1].v = true;
        }
    }
    public static boolean checkWin(char [][] cc) {
        for (int i=0;i<3;i++) {
            if (cc[i][0]=='M'&&cc[i][1]=='O'&&cc[i][2]=='O') return true;
            if (cc[0][i]=='M'&&cc[1][i]=='O'&&cc[2][i]=='O') return true;
            if (cc[i][0]=='O'&&cc[i][1]=='O'&&cc[i][2]=='M') return true;
            if (cc[0][i]=='O'&&cc[1][i]=='O'&&cc[2][i]=='M') return true;
        }
        if (cc[0][0]=='M' && cc[1][1]=='O' && cc[2][2]=='O') return true;
        if (cc[0][2]=='M' && cc[1][1]=='O' && cc[2][0]=='O') return true;
        if (cc[0][0]=='O' && cc[1][1]=='O' && cc[2][2]=='M') return true;
        if (cc[0][2]=='O' && cc[1][1]=='O' && cc[2][0]=='M') return true;
        return false;
    }
    public static void genCon(int x, char [][] config, HashMap<Integer, Pair> map) {
        for (int i=8;i>-1;i--) {
            Pair p = map.get(i);
            if (x>=2*Math.pow(3, i)) {
                config[p.a][p.b] = 'M';
                x-=2*Math.pow(3, i);
            } else if (x>=Math.pow(3, i)) {
                config[p.a][p.b] = 'O';
                x-=Math.pow(3, i);
            } else {
                config[p.a][p.b] = '.';
            }
        }
    }
    public static void set(Node [][] x) {
        for (Node [] a : x) {
            for (Node n : a) {
                if (n.c=='#') n.v = true;
                else n.v = false;
            }
        }
    }
}
class Node {
    char c;
    int x;
    int y;
    boolean v;
    public Node() {
        c = '.';
        x = -1;
        y = -1;
    }
}
class Pair {
    int a, b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
}