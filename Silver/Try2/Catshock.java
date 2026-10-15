import java.util.*;
import java.io.*;

public class Catshock {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            TreeSet<Integer>[] adj = new TreeSet[N];
            int[] type = new int[N];
            int[] dist = new int[N];
            boolean[] v = new boolean[N];
            for (int i=0;i<N;i++) adj[i] = new TreeSet<>();
            for (int i=0;i<N-1;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj[a].add(b);
                adj[b].add(a);
            }
            Queue<Integer> q = new LinkedList<>();
            ArrayDeque<Integer> l1 = new ArrayDeque<>();
            ArrayDeque<Integer> l2 = new ArrayDeque<>();
            q.add(0);
            v[0] = true;
            type[0] = 1;
            while (!q.isEmpty()) {
                int cur = q.poll();
                for (int nei : adj[cur]) {
                    if (!v[nei]) {
                        v[nei] = true;
                        type[nei] = 3 - type[cur];
                        q.add(nei);
                    }
                }
                if (adj[cur].size()==1 && cur!=N-1) {
                    if (type[cur]==1) l1.add(cur);
                    else l2.add(cur);
                }
            }
            for (int i=0;i<N;i++) v[i] = false;
            q.add(N-1);
            v[N-1] = true;
            while (!q.isEmpty()) {
                int cur = q.poll();
                for (int nei : adj[cur]) {
                    if (!v[nei]) {
                        v[nei] = true;
                        dist[nei] = dist[cur]+1;
                        q.add(nei);
                    }
                }
            }
            for (int i=0;i<N;i++) v[i] = false;
            StringBuilder ans = new StringBuilder();
            int t = 2;
            int ops = 0;
            while (l1.size()>0 || l2.size()>0) {
                if (t==2) {
                    if (l2.isEmpty()) ans.append("1\n");
                    else {
                        ops++;
                        int rem = l2.poll();
                        ans.append("2 "+(rem+1)+"\n1\n");
                        adj[adj[rem].first()].remove(rem);
                        if (adj[adj[rem].first()].size()==1 && adj[rem].first()!=N-1)
                            l1.add(adj[rem].first());
                    }
                }
                else {
                    if (l1.isEmpty()) ans.append("1\n");
                    else {
                        ops++;
                        int rem = l1.poll();
                        ans.append("2 "+(rem+1)+"\n1\n");
                        adj[adj[rem].first()].remove(rem);
                        if (adj[adj[rem].first()].size()==1 && adj[rem].first()!=N-1)
                            l2.add(adj[rem].first());
                    }
                }
                t = 3-t;
                ops++;
            }
            pw.println(ops);
            pw.print(ans);
        }
        pw.close();
        br.close();
    }
}