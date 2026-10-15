import java.util.*;
import java.io.*;

public class Lightson {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("lightson.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("lightson.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        //st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        //System.out.println(N + " " + M);
        Node [][] Arr = new Node[N][N];
        Switch [] S = new Switch[M];
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {Arr[i][j] = new Node();}
        }
        Arr[0][0].ON = true;
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            S[i] = new Switch(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            S[i].xr--;S[i].xs--;S[i].yr--;S[i].ys--;
        }
        br.close();
        floodFill(Arr, 0, 0, S, N);
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (Arr[i][j].ON) {
                    if ((i>0 && Arr[i-1][j].visited)||(j>0 && Arr[i][j-1].visited)||(i<N-1 && Arr[i+1][j].visited)||(j<N-1 && Arr[i][j+1].visited)) {
                        floodFill(Arr, i, j, S, N);
                    }
                }
            }
        }
        int ans = 0;
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {if (Arr[i][j].ON) {ans++;}}
        }
        pw.println(ans);
        //System.out.println(Arr[0][0].visited);
        pw.close();
    }
    public static void floodFill(Node [][] Arr, int x, int y, Switch [] S, int N) {
        //int toReturn = 0;
        if (x<0 || y<0 || x>=N || y>=N) {return;}
        if (!Arr[x][y].ON || Arr[x][y].visited) {return;}
        Arr[x][y].visited = true; 
        for (Switch a : S) {
            if (a.xs==x && a.ys==y) {
                Arr[a.xr][a.yr].ON=true;
                if ((a.xr>0 && Arr[a.xr-1][a.yr].visited)||(a.yr>0 && Arr[a.xr][a.yr-1].visited)||(a.xr<N-1 && Arr[a.xr+1][a.yr].visited)||(a.yr<N-1 && Arr[a.xr][a.yr+1].visited)) {
                    floodFill(Arr, a.xr, a.yr, S, N);
                }
            }
        }
        floodFill(Arr, x-1, y, S, N);
        floodFill(Arr, x+1, y, S, N);
        floodFill(Arr, x, y-1, S, N);
        floodFill(Arr, x, y+1, S, N);
        
        return;
    }
}
final class Node {
    boolean ON;
    boolean visited;
    public Node() {
        this.ON = false;
        this.visited = false;
    }
}
final class Switch {
    int xs;
    int ys;
    int xr;
    int yr;
    public Switch(int a, int b, int c, int d) {
        this.xs = a;
        this.ys = b;
        this.xr = c;
        this.yr = d;
    }
}