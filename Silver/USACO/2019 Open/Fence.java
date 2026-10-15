import java.util.*;
import java.io.*;

public class Fence {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("fenceplan.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("fenceplan.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = nextInt(st);
        int M = nextInt(st);
        Cow [] Cows = new Cow[N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            Cows[i] = new Cow(nextInt(st), nextInt(st));
        }
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int a = nextInt(st); int b = nextInt(st);
            a--;b--;
            Cows[a].Adj.add(b);
            Cows[b].Adj.add(a);
        }
        br.close();
        int ansact = Integer.MAX_VALUE;
        for (int i=0;i<N;i++) {
            if (Cows[i].visited) {continue;}
            int ans = Integer.MAX_VALUE;
            Stack<Integer> DFS = new Stack<Integer>();
            DFS.push(i);
            int maxX=0, minX=Integer.MAX_VALUE,maxY=0, minY=Integer.MAX_VALUE;
            while(DFS.size()>0) {
                int A = DFS.pop();
                Cows[A].visited = true;
                maxX = Math.max(maxX, Cows[A].x);
                maxY = Math.max(maxY, Cows[A].y);
                minX = Math.min(minX, Cows[A].x);
                minY = Math.min(minY, Cows[A].y);
                for (int j : Cows[A].Adj) {
                    if (!Cows[j].visited) {DFS.push(j);}
                }
            }
            ans = maxX + maxY - minX - minY;ans*=2;
            ansact = Math.min(ans, ansact);
        }
        pw.println(ansact);
        pw.close();
    }
    public static int nextInt(StringTokenizer s) {return Integer.parseInt(s.nextToken());}
}
final class Cow {
    int x;
    int y;
    ArrayList<Integer> Adj;
    boolean visited;
    public Cow(int _x, int _y) {
        this.x = _x;
        this.y = _y;
        this.Adj = new ArrayList<Integer>();
        this.visited = false;
    }
}