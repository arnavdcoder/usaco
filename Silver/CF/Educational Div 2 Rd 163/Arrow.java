import java.util.*;
import java.io.*;

public class Arrow {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        char [][] Arr;
        boolean [][] visited;
        Stack<Pos> DFS;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Arr = new char [2][N];
            for (int i=0;i<2;i++) {
                st = new StringTokenizer(br.readLine());
                String S = st.nextToken();
                for (int j=0;j<N;j++) {
                    Arr[i][j] = S.charAt(j);
                }
            }
            if (N==2) {pw.println("YES");continue;}
            visited = new boolean[2][N];
            DFS = new Stack<Pos>();
            DFS.push(new Pos(0, 0));
            while (DFS.size()>0) {
                Pos p = DFS.pop();
                int i = p.x;
                int j = p.y;
                visited[i][j] = true;
                //System.out.println(i + " " + j);
                if (i==1 && j==N-1) {break;}
                if (j>1) {
                    if (Arr[i][j-1]=='<' && !visited[i][j-2]) {
                        DFS.push(new Pos(i, j-2));
                    }
                } if (j<N-1) {
                    if (Arr[i][j+1]=='>' && !visited[i][j+2]) {
                        DFS.push(new Pos(i, j+2));
                    }
                }
                if (i==0) {
                    if (Arr[1][j]=='<' && !visited[1][j-1]) {
                        DFS.push(new Pos(1, j-1));
                    } else if (Arr[1][j]=='>' && !visited[1][j+1]) {
                        DFS.push(new Pos(1, j+1));
                    }
                } else {
                    if (Arr[0][j]=='<' && !visited[0][j-1]) {
                        DFS.push(new Pos(0, j-1));
                    } else if (Arr[0][j]=='>' && !visited[0][j+1]) {
                        DFS.push(new Pos(0, j+1));
                    }
                }
            }
            if (visited[1][N-1]) pw.println("YES");
            else pw.println("NO");
        }    
        pw.close();
        br.close();
    }
}
final class Pos {
    int x;
    int y;
    public Pos(int _x, int _y) {
        this.x = _x;
        this.y = _y;
    }
}