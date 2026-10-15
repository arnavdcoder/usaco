import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int startx = Integer.parseInt(st.nextToken());startx--;
        int starty = Integer.parseInt(st.nextToken());starty--;
        st = new StringTokenizer(br.readLine());
        int llimit = Integer.parseInt(st.nextToken()); 
        int rlimit = Integer.parseInt(st.nextToken());
        char [][] Arr = new char[N][M];
        Node [][] Narr = new Node[N][M];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<M;j++) {
                Arr[i][j] = S.charAt(j);
                Narr[i][j] = new Node(i, j);
            }
        }
        Queue<Pair> Q = new LinkedList<Pair>();
        Q.add(new Pair(startx, starty));
        Narr[startx][starty].v = true;
        Narr[startx][starty].x = 0;
        Narr[startx][starty].y = 0;
        while (Q.size()>0) {
            Pair P = Q.poll();
            Node curr = Narr[P.r][P.c];
            if (curr.r>0 && Arr[curr.r-1][curr.c]=='.' && !Narr[curr.r-1][curr.c].v && curr.x<=llimit && curr.y<=rlimit) {
                Narr[curr.r-1][curr.c].v = true;
                Narr[curr.r-1][curr.c].x = curr.x;
                Narr[curr.r-1][curr.c].y = curr.y;
                Q.add(new Pair(curr.r-1, curr.c));
            }
            if (curr.r<N-1 && Arr[curr.r+1][curr.c]=='.' && !Narr[curr.r+1][curr.c].v && curr.x<=llimit && curr.y<=rlimit) {
                Narr[curr.r+1][curr.c].v = true;
                Narr[curr.r+1][curr.c].x = curr.x;
                Narr[curr.r+1][curr.c].y = curr.y;
                Q.add(new Pair(curr.r+1, curr.c));
            }
            if (curr.c>0 && Arr[curr.r][curr.c-1]=='.' && !Narr[curr.r][curr.c-1].v && curr.x<llimit && curr.y<=rlimit) {
                Narr[curr.r][curr.c-1].v = true;
                Narr[curr.r][curr.c-1].x = curr.x+1;
                Narr[curr.r][curr.c-1].y = curr.y;
                Q.add(new Pair(curr.r, curr.c-1));
            }
            if (curr.c<N-1 && Arr[curr.r][curr.c+1]=='.' && !Narr[curr.r][curr.c+1].v && curr.x<=llimit && curr.y<rlimit) {
                Narr[curr.r][curr.c+1].v = true;
                Narr[curr.r][curr.c+1].x = curr.x;
                Narr[curr.r][curr.c+1].y = curr.y+1;
                Q.add(new Pair(curr.r, curr.c+1));
            }
        }
        int ans = 0;
        for (int i=0;i<N;i++) {
            for (int j=0;j<M;j++) {
                if (Narr[i][j].v) {
                    ans++;
                    //pw.println(i + " " + j);
                }
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
class Node {
    int r;
    int c;
    boolean v;
    int x;
    int y;
    public Node(int _r, int _c) {
        this.r = _r;
        this.c = _c;
        this.v = false;
        this.y = 0;
        this.x = 0;
    }
}
class Pair {
    int r;
    int c;
    public Pair(int _r, int _c) {
        this.r = _r;
        this.c = _c;
    }
}