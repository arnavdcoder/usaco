import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        Node [] Ns = new Node[N];
        for (int i=0;i<N;i++) {
            Ns[i] = new Node(i+1, Integer.parseInt(st.nextToken()));
        }
        Arrays.sort(Ns);
        ArrayList<Edge> e = new ArrayList<Edge>();
        if ((N>1 && Ns[0].d==Ns[1].d) || Ns[0].d!=0) pw.println(-1);
        else {
            boolean pos = true;
            int home = 0;
            int p = 1;
            int homeNum = Ns[home].d;
            while (p<N) {
                int pNum = Ns[p].d;
                if (homeNum!=pNum-1) {
                    pos = false;
                    break;
                }
                while (p<N && Ns[p].d==pNum && Ns[home].d==homeNum) {
                    if (Ns[home].edges<K) {
                        e.add(new Edge(Ns[home].num, Ns[p].num));
                        Ns[home].edges++;
                        Ns[p].edges++;
                        p++;
                    } else {
                        home++;
                    }
                }
                if (p<N && Ns[p].d==pNum && Ns[home].d!=homeNum) {
                    pos = false;
                    break;
                }
                while (p<N && home<p && Ns[home].d==homeNum) home++;
                homeNum = Ns[home].d;
            }
            if (!pos) pw.println(-1);
            else {
                pw.println(e.size());
                for (Edge ed : e) {
                    pw.println(ed.b + " " + ed.r);
                }
            }
        }
        pw.close();
        br.close();
    }
}
class Node implements Comparable<Node> {
    int d;
    int num;
    int edges;
    public Node(int n, int dist) {
        d = dist;
        num = n;
        edges = 0;
    }
    public int compareTo(Node o) {
        return Integer.compare(d, o.d);
    }
}
class Edge {
    int b, r;
    public Edge(int x, int y) {
        this.b = x;
        this.r = y;
    }
}