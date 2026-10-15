import java.util.*;
import java.io.*;

public class Mootube {
    public static void main(String[] args) throws IOException {
        String problem = "mootube.";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader(problem+"in"));
        pw = new PrintWriter(new FileWriter(problem+"out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        Edge [] edges = new Edge[N-1];
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            edges[i] = new Edge(st.nextToken(), st.nextToken(), st.nextToken());
        }
        Arrays.sort(edges);
        Query [] queries = new Query[Q];
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            queries[i] = new Query(st.nextToken(), st.nextToken(), i);
        }
        br.close();
        Arrays.sort(queries);
        Dsu dsu = new Dsu(N);
        int edge = 0;
        for (int i=0;i<Q;i++) {
            while (edge<N-1 && edges[edge].r>=queries[i].k) {
                dsu.merge(edges[edge].p, edges[edge++].q);
            }
            queries[i].ans = dsu.sizes[dsu.find(queries[i].v)]-1;
        }
        Arrays.sort(queries, new Ans());
        for (Query q : queries) {
            pw.println(q.ans);
        }
        pw.close();
    }
    static class Dsu {
        int [] parents;
        int [] sizes;
        public Dsu(int size) {
            parents = new int[size];
            sizes = new int[size];
            for (int i=0;i<size;i++) {
                parents[i] = i;
                sizes[i] = 1;
            }
        }
        public int find(int v) {
            return parents[v]==v ? v : (parents[v]=find(parents[v]));
        }
        public boolean merge(int v1, int v2) {
            int root1 = find(v1);
            int root2 = find(v2);
            if (root1==root2) 
                return false;
            if (sizes[root1]<sizes[root2]) {
                parents[root1] = root2;
                sizes[root2]+=sizes[root1];
            } else {
                parents[root2] = root1;
                sizes[root1]+=sizes[root2];
            }
            return true;
        }
        public boolean connected(int v1, int v2) {
            return find(v1)==find(v2);
        }
    }
    static class Ans implements Comparator<Query> {
        public int compare(Query one, Query two) {
            return Integer.compare(one.id, two.id);
        }
    }
    static class Query implements Comparable<Query> {
        int v, id;
        long k;
        int ans;
        public Query(String k, String v, int i) {
            this.k = Long.parseLong(k);
            this.v = Integer.parseInt(v)-1;
            id = i;
        }
        public int compareTo(Query q) {
            return Long.compare(q.k, k);
        }
    }
    static class Edge implements Comparable<Edge> {
        int p, q;
        long r;
        public Edge(String p, String q, String r) {
            this.p = Integer.parseInt(p)-1;
            this.q = Integer.parseInt(q)-1;
            this.r = Long.parseLong(r);
        }
        public int compareTo(Edge e) {
            return Long.compare(e.r, r);
        }
    }
}
