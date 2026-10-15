import java.util.*;
import java.io.*;

public class Wormhole {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("wormsort.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("wormsort.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int [] Cows = new int [N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Cows[i] = Integer.parseInt(st.nextToken());
        }
        int [][] Holes = new int [M][3];
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            Holes[i][0] = Integer.parseInt(st.nextToken());
            Holes[i][1] = Integer.parseInt(st.nextToken());
            Holes[i][2] = Integer.parseInt(st.nextToken());
        }
        br.close();
        Arrays.sort(Holes, (a, b) -> Integer.compare(b[2], a[2]));
        //for (int [] Arr : Holes) {System.out.println(Arrays.toString(Arr));}
        Node [] Nodes = new Node[N];
        for (int i=0;i<N;i++) {
            Nodes[i] = new Node(Cows[i]-1, i);
        }
        for (int i=0;i<M;i++) {
            Nodes[Holes[i][0]-1].Adj.add(new Edge(Holes[i][1]-1, Holes[i][2]));
            Nodes[Holes[i][1]-1].Adj.add(new Edge(Holes[i][0]-1, Holes[i][2]));
        }
        int index=0;
        while (Cows[index]-1==index) {index++;}
        pw.println(bs(Holes[0][2], Nodes, index));
        pw.close();
    }
    public static boolean f(Node [] N, int min, int start) {
        reset(N);
        Stack<Integer> DFS = new Stack<Integer>();
        HashSet<Integer> Visited = new HashSet<Integer>();
        DFS.push(start);
        while (DFS.size()>0) {
            int x = DFS.pop();
            N[x].visited = true;
            Visited.add(x);
            for (Edge E : N[x].Adj) {
                if (E.val>=min && !N[E.pos].visited) {DFS.push(E.pos);}
            }
        }
        for (int X : Visited) {if (!Visited.contains(N[X].num)) {return false;}}
        return true;
    }
    public static void reset(Node [] N) {for (Node A : N) {A.visited=false;}}
    public static int bs(int max, Node [] N, int start) {
        int lo = 1;
        int hi = max;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1)/2;
            if (f(N, mid, start)) {
                lo = mid;
            } else {
                hi = mid-1;
            }
        }
        return lo;
    }
}
final class Node implements Comparable<Node> {
    int num;
    int pos;
    ArrayList<Edge> Adj;
    boolean visited;
    public Node(int i, int p) {this.num=i;this.Adj = new ArrayList<Edge>();this.visited=false;this.pos =p;}
    public int compareTo(Node o) {return Integer.compare(pos, o.pos);}
    
}
final class Edge {
    int pos;
    int val;
    public Edge(int a, int b) {
        this.pos = a;
        this.val = b;
    }
}