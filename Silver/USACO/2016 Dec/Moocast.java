import java.util.*;
import java.io.*;

public class Moocast {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("moocast.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("moocast.out"));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        Cow [] Cows = new Cow [N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            Cows[i] = new Cow(nextInt(st), nextInt(st), nextInt(st));
        }
        br.close();
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (i==j) {continue;}
                double val = Math.pow((Cows[i].y - Cows[j].y),2) + Math.pow((Cows[i].x-Cows[j].x),2);
                //System.out.println(val + " " + (Cows[i].P^2));
                if (val <= Math.pow(Cows[i].P, 2)) {
                    Cows[i].Adj.add(j);
                }
            }
        }
        int ansact = 0;
        for (int i=0;i<N;i++) {
            int ans = 0;
            Stack<Integer> DFS = new Stack<Integer>();
            reset(Cows);
            DFS.push(i);
            while (DFS.size()>0) {
                int A = DFS.peek();
                Cows[A].visited=true;
                DFS.pop();
                for (int j : Cows[A].Adj) {
                    if (!Cows[j].visited) {DFS.push(j);}
                }
            }
            for (int j=0;j<N;j++) {
                if (Cows[j].visited == true) {ans++;}
            }
            ansact = Math.max(ansact, ans);
        }
        pw.println(ansact);
        pw.close();
    }
    public static int nextInt(StringTokenizer s) {
        return Integer.parseInt(s.nextToken());
    }
    public static void reset(Cow [] Cs) {for (Cow C : Cs) {C.visited = false;}}
}
final class Cow {
    int x;
    int y;
    int P;
    ArrayList<Integer> Adj;
    boolean visited;
    public Cow(int _x, int _y, int _P) {
        this.x = _x;
        this.y = _y;
        this.P = _P;
        this.Adj = new ArrayList<Integer>();
        this.visited = false;
    }
}