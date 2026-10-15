import java.util.*;
import java.io.*;

public class Closing {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("closing.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("closing.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Neighbors [] Adj = new Neighbors[N];
        for (int i=0;i<N;i++) {Adj[i] = new Neighbors();}
        int [] Elims = new int [N];
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());a--;
            int b = Integer.parseInt(st.nextToken());b--;
            Adj[a].n().add(b);
            Adj[b].n().add(a);
        }
        for (int i=0;i<N;i++) {
            Elims[i] = Integer.parseInt(br.readLine());Elims[i]--;
        }
        ArrayList<Integer> Avoid = new ArrayList<Integer>();
        Queue<Integer> q;
        boolean [] visited = new boolean [N];
        for (int i=-1;i<N-1;i++) {
            Arrays.fill(visited, false);
            if (i>=0) {Avoid.add(Elims[i]);}
            q = new LinkedList<Integer>();
            for (int j : Avoid) {visited[j]=true;}
            q.add(Elims[N-1]);
            while (q.size()>0) {
                int curr = q.peek();
                q.poll();
                visited[curr] = true;
                for (int nei : Adj[curr].n()) {if (!visited[nei]) {q.add(nei);}}
            }
            String ans = "YES";
            for (boolean j : visited) {if (!j) {ans = "NO";break;}}
            pw.println(ans);
        } 
        pw.close();
    }
}
final class Neighbors {
    ArrayList<Integer> Ns;
    boolean visited;
    public Neighbors() {this.Ns = new ArrayList<Integer>();this.visited = false;}
    public ArrayList<Integer> n() {return this.Ns;}
}