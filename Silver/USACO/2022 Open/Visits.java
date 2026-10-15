import java.util.*;
import java.io.*;

public class Visits {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] adj = new int[N+1];
        long [] vals = new long[N+1];
        long tot = 0;
        for (int i=1;i<N+1;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int nei = Integer.parseInt(st.nextToken());
            long val = Long.parseLong(st.nextToken());
            adj[i] = nei;
            vals[i] = val;
            tot+=val;
        }
        boolean [] vis = new boolean[N+1];
        for (int i=1;i<N+1;i++) {
            if (vis[i]) continue;
            ArrayDeque<Integer> dfs = new ArrayDeque<>();
            boolean [] v = new boolean[N+1];
            dfs.push(i);
            vis[i] = true;
            v[i] = true;
            int cyc = i;
            boolean cont = true;
            while (!dfs.isEmpty()) {
                int cur = dfs.pop();
                if (vis[adj[cur]] && !v[adj[cur]]) {
                    cont = false;
                    break;
                }
                else if (v[adj[cur]]) {
                    cyc = adj[cur];
                } else {
                    vis[adj[cur]] = true;
                    v[adj[cur]] = true;
                    dfs.add(adj[cur]);
                }
            }
            if (!cont) continue;
            int cur = adj[cyc];
            long min = vals[cyc];
            while (cur!=cyc) {
                min = Math.min(vals[cur], min);
                cur = adj[cur];
            }
            tot-=min;
        }
        pw.println(tot);
        pw.close();
    }
}