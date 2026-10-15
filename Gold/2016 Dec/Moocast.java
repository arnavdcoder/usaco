import java.util.*;
import java.io.*;

public class Moocast {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("moocast.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("moocast.out"));
        int N = Integer.parseInt(br.readLine());
        ArrayList<Cow> Cows = new ArrayList<Cow>();
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            Cows.add(new Cow(a, b));
        }
        br.close();
        //System.out.println(f(Cows, 17, N));
        pw.println(bs(N, Cows));
        pw.close();
    }
    public static int bs(int N, ArrayList<Cow> Cow) {
        int lo = 1;
        int hi = 625000000;
        while (lo < hi) {
            int mid = lo + (hi - lo)/2;
            if (f(Cow, mid, N)) {
                hi = mid;
            } else {
                lo = mid+1;
            }
        }
        return lo;
    }
    public static boolean f(ArrayList<Cow> Cows, int X, int N) {
        reset(Cows);
        for (int i=0;i<N;i++) {
            for (int j=i+1;j<N;j++) {
                int exp = (int) (Math.pow((double)Cows.get(i).x-Cows.get(j).x, 2) + Math.pow((double)Cows.get(i).y-Cows.get(j).y, 2));
                if (exp<=X) {
                    Cows.get(i).Adj.add(j);
                    Cows.get(j).Adj.add(i);
                }
            }
        }
        Stack<Integer> DFS = new Stack<Integer>();
        DFS.push(0);
        while (DFS.size()>0) {
            int j = DFS.pop();
            Cows.get(j).visited = true;
            for (int pos : Cows.get(j).Adj) {
                if (!Cows.get(pos).visited) {
                    DFS.push(pos);
                }
            }
        }
        for (Cow C : Cows) {if (!C.visited) {return false;}}
        return true;
    }
    public static void reset(ArrayList<Cow> Arr) {
        for (Cow C : Arr) {C.Adj.clear();C.visited=false;}
    }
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