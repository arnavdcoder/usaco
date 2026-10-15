import java.util.*;
import java.io.*;

public class Tree {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        List<Integer>[] adj;
        while (T-->0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            adj = new ArrayList[N];
            for (int i=0;i<N;i++) {
                adj[i] = new ArrayList<>();
            }
            for (int i=1;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken())-1;
                int v = Integer.parseInt(st.nextToken())-1;
                adj[u].add(v);
                adj[v].add(u);
            }
            int [] par = new int[N];
            int [] sub = new int[N];
            Arrays.fill(sub, 1);
            dfs(0, par, adj, sub, -1);
            long ans = N;
            for (int i=0;i<N;i++) {
                for (int nei : adj[i]) {
                    if (nei==par[i]) {
                        if (sub[i]>=k) ans+=N-sub[i];
                    } else {
                        if (N-sub[nei]>=k) ans+=sub[nei];
                    }
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
    public static void dfs(int node, int [] par, List<Integer>[] adj, int [] sub, int p) {
        par[node] = p;
        for (int child : adj[node]) {
            if (child==p) continue;
            dfs(child, par, adj, sub, node);
            sub[node]+=sub[child];
        }
    }
}