import java.util.*;
import java.io.*;

public class Radachamomile {

    static int timer;

    static class Edge {
        int to, id;
        Edge(int t, int i) { to = t; id = i; }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            List<List<Edge>> adj = new ArrayList<>();
            for (int i = 0; i < N; i++) adj.add(new ArrayList<>());

            for (int i = 0; i < M; i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken()) - 1;
                int b = Integer.parseInt(st.nextToken()) - 1;
                adj.get(a).add(new Edge(b, i));
                adj.get(b).add(new Edge(a, i));
            }

            int[] disc = new int[N];
            int[] low = new int[N];
            int[] parent = new int[N];
            boolean[] used = new boolean[N];
            boolean[] isBridge = new boolean[M];

            Arrays.fill(disc, -1);
            Arrays.fill(parent, -1);
            timer = 0;

            for (int i = 0; i < N; i++) {
                if (!used[i])
                    dfs(i, -1, adj, used, disc, low, parent, isBridge);
            }

            int[] ans = new int[N];
            int[] dist = new int[N];
            Arrays.fill(ans, N + M);
            Arrays.fill(dist, N + M);

            ArrayDeque<Integer> q = new ArrayDeque<>();

            for (int i = 0; i < M; i++) {
                if (isBridge[i]) {
                    for (int v = 0; v < N; v++) {
                        for (Edge e : adj.get(v)) {
                            if (e.id == i) {
                                ans[v] = Math.min(ans[v], i + 1);
                                if (dist[v] > 0) {
                                    dist[v] = 0;
                                    q.add(v);
                                }
                            }
                        }
                    }
                }
            }

            while (!q.isEmpty()) {
                int v = q.poll();
                for (Edge e : adj.get(v)) {
                    int to = e.to;
                    if (dist[to] > dist[v] + 1) {
                        dist[to] = dist[v] + 1;
                        ans[to] = ans[v];
                        q.add(to);
                    } else if (dist[to] == dist[v] + 1) {
                        ans[to] = Math.min(ans[to], ans[v]);
                    }
                }
            }

            int Q = Integer.parseInt(br.readLine());
            while (Q-- > 0) {
                int v = Integer.parseInt(br.readLine()) - 1;
                pw.println(ans[v] == N + M ? -1 : ans[v]);
            }
        }

        pw.close();
    }

    static void dfs(int v, int pe, List<List<Edge>> adj,
                    boolean[] used, int[] disc, int[] low,
                    int[] parent, boolean[] isBridge) {

        used[v] = true;
        disc[v] = low[v] = timer++;

        for (Edge e : adj.get(v)) {
            int to = e.to;
            if (e.id == pe) continue;

            if (used[to]) {
                low[v] = Math.min(low[v], disc[to]);
            } else {
                parent[to] = v;
                dfs(to, e.id, adj, used, disc, low, parent, isBridge);
                low[v] = Math.min(low[v], low[to]);
                if (low[to] > disc[v]) {
                    isBridge[e.id] = true;
                }
            }
        }
    }
}
