import java.util.*;
import java.io.*;

public class Reachablepairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        char[] bitstr = (st = new StringTokenizer(br.readLine())).nextToken().toCharArray();
        Node [] nodes = new Node[N];
        for (int i=0;i<N;i++)
            nodes[i] = new Node(i, bitstr[i]=='1');
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int n1 = Integer.parseInt(st.nextToken())-1;
            int n2 = Integer.parseInt(st.nextToken())-1;
            nodes[n1].add(n2);
            nodes[n2].add(n1);
        }
        Dsu dsu = new Dsu(N);
        for (int i=0;i<N;i++) {
            if (!nodes[i].active) continue;
            for (int neigh : nodes[i].neighs) {
                if (nodes[neigh].active)
                    dsu.merge(i, neigh, true);
            }
        }
        long [] ans = new long[N];
        for (int i=N-1;i>=0;i--) {
            nodes[i].activate();
            for (int neigh : nodes[i].neighs) {
                if (nodes[neigh].active)
                    dsu.merge(i, neigh, true);
            }
            dsu.activate(i);
            ans[i] = dsu.pairs;
        }
        for (int i=0;i<N;i++)
            pw.println(ans[i]);
        pw.close();
    }
    static class Node {
        TreeSet<Integer> neighs;
        int num;
        boolean active;
        public Node(int i, boolean on) {
            num = i;
            active = on;
            neighs = new TreeSet<>();
        }
        public void add(int neigh) {
            neighs.add(neigh);
        }
        public boolean activate() {
            boolean tr = !active;
            active = true;
            return tr;
        }
    }
    static class Dsu {
        long pairs;
        int [] parents;
        int [] sizes;
        public void activate(int v) {
            pairs+=sizes[find(v)]++;
        }
        public Dsu(int size) {
            pairs = 0;
            parents = new int[size];
            sizes = new int[size];
            for (int i=0;i<size;i++) {
                parents[i] = i;
                sizes[i] = 0;
            }
        }
        public int find(int v) {
            return parents[v]==v ? v : (parents[v]=find(parents[v]));
        }
        public boolean merge(int v1, int v2, boolean mod) {
            int root1 = find(v1);
            int root2 = find(v2);
            if (root1==root2) 
                return false;
            if (mod) pairs+=(long)sizes[root1]*sizes[root2];
            parents[Math.max(root1, root2)] = Math.min(root1, root2);
            sizes[Math.min(root1, root2)]+=sizes[Math.max(root1, root2)];
            /*if (sizes[root1]<sizes[root2]) {
                parents[root1] = root2;
                sizes[root2]+=sizes[root1];
            } else {
                parents[root2] = root1;
                sizes[root1]+=sizes[root2];
            }*/
            return true;
        }
        public boolean connected(int v1, int v2) {
            return find(v1)==find(v2);
        }
    }
}
