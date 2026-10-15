import java.util.*;
import java.io.*;

public class Gifts {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [][] Pref = new int [N][N];
        for (int i=0;i<N;i++) {
            StringTokenizer st =new StringTokenizer(br.readLine());
            for (int j=0;j<N;j++) {
                Pref[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        br.close();
        ArrayList<Node> Nodes = new ArrayList<Node>();
        for (int i=0;i<N;i++) {
            Nodes.add(new Node(i+1));
            int index = 0;
            while (index<N && Pref[i][index]!=i+1) {
                Nodes.get(i).Adj.add(Pref[i][index]);
                index++;
            }
        }
        for (int i=0;i<N;i++) {
            Stack<Integer> dfs = new Stack<Integer>();
            dfs.push(i);
            boolean [] visited = new boolean[N];
            Arrays.fill(visited, false);
            while (dfs.size()>0) {
                int x = dfs.pop();
                visited[x] = true;
                for (int e:Nodes.get(x).Adj) {
                    if (!visited[e-1]) {dfs.push(e-1);}
                }
            }
            for (int j=0;j<N;j++) {
                if (visited[Pref[i][j]-1]) {Nodes.get(i).allNs.add(Pref[i][j]);}
            }
        }
        //for (Node a : Nodes) {System.out.println(a.val + " " + a.allNs);}
        for (int i=0;i<N;i++) {
            for (int b : Nodes.get(i).allNs) {
                if (Nodes.get(b-1).allNs.contains(i+1)) {pw.println(b);break;}
            }
        }
        pw.close();
    }
}
class Node {
    int val;
    ArrayList<Integer> Adj;
    boolean visited;
    Queue<Integer> allNs;
    public Node(int i) {this.val=i;Adj = new ArrayList<Integer>();visited= false;allNs = new LinkedList<>();}
}
