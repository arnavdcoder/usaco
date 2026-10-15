import java.util.*;
import java.io.*;

public class Reachabilityandtree {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            /*if (T!=4 && u==152) {
                pw.println(N);
                for (int i=0;i<N-1;i++) {
                    pw.println(br.readLine());
                }
                break;
            }*/
            Node [] arr = new Node[N];
            for (int i=0;i<N;i++)
                arr[i] = new Node(i+1);
            for (int i=0;i<N-1;i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                arr[a].add(b);arr[b].add(a);
            }
            /*if (T!=4 && u!=152)
                continue;*/
            if (N==2) {
                pw.println("no");
                continue;
            }
            if (N==3) {
                pw.println("YES");
                for (int i=0;i<N;i++) {
                    if (arr[i].adj.size()==2) {
                        boolean rev = false;
                        for (int x : arr[i].adj) {
                            if (!rev)
                                pw.println((i+1)+" "+(x+1));
                            else 
                                pw.println((x+1)+" "+(i+1));
                            rev = !rev;
                        }
                        break;
                    }
                }
                continue;
            }
            boolean no = true;
            int spec = 0;
            for (int i=0;i<N;i++) {
                if (arr[i].adj.size()==2) {
                    no = false;
                    spec = i;
                    break;
                }
            }
            if (no) {
                pw.println("no");
                continue;
            } else {
                pw.println("yes");
            }
            Queue<Bfs> bfs = new LinkedList<>();
            bfs.add(new Bfs(spec, false, 0));
            arr[spec].v();
            while (!bfs.isEmpty()) {
                Bfs cur = bfs.poll();
                boolean rev = !cur.rev;
                boolean first = true;
                for (int n : arr[cur.node].adj) {
                    if (!arr[n].v) {
                        arr[n].v();
                        bfs.add(new Bfs(n, rev, 0));
                        if (!cur.rev)
                            pw.println((cur.node+1)+" "+(n+1));
                        else
                            pw.println((n+1)+" "+(cur.node+1));
                        if (cur.node==spec && first) {
                            cur.rev = !cur.rev;
                            rev = !rev;
                            first = false;
                        }
                    }

                }
            }
        }
        pw.close();
    }
    static class Bfs {
        boolean rev;
        int dist;
        int node;
        public Bfs(int n, boolean b, int d) {
            node = n;
            dist = d;
            rev = b;
        }
    }
    static class Node {
        int id;
        boolean v;
        TreeSet<Integer> adj;
        public Node(int i) {
            id = i;
            adj = new TreeSet<>();
        }
        public void add(int x) {
            adj.add(x);
        }
        public void v() {
            v = true;
        }
        public void reset() {
            v = false;
        }
    }
}