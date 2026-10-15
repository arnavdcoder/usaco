import java.util.*;
import java.io.*;

public class D2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            //System.out.println(T);
            int N = Integer.parseInt(br.readLine());
            List<Integer>[] adj = new ArrayList[N];
            for (int i=0;i<N;i++) adj[i] = new ArrayList<>();
            for (int i=1;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj[a].add(b);
                adj[b].add(a);
            }
            int [] dist = new int[N];
            int [] par = new int[N];
            List<Integer>[] depths = new ArrayList[N];
            for (int i=0;i<N;i++) depths[i] = new ArrayList<>();
            Queue<Integer> q = new ArrayDeque<>();
            q.add(0);
            par[0] = -1;
            dist[0] = 0;
            depths[0].add(0);
            while (!q.isEmpty()) {
                int v = q.poll();
                for (int child : adj[v]) {
                    if (child==par[v]) continue;
                    par[child] = v;
                    dist[child] = dist[v]+1;
                    depths[dist[child]].add(child);
                    q.add(child);
                }
            }
            int [] group = new int[N];
            for (int i=1;i<N;i++) {
                if (depths[i].isEmpty()) break;
                TreeSet<Integer> unused = new TreeSet<>();
                for (int j=0;j<=depths[i].size();j++)
                    unused.add(j);
                //lvl = depths[i], sz = depths[i].size()
                for (int j=0;j<depths[i].size();j++) {
                    int cur = depths[i].get((j+1)%(depths[i].size()));
                    int p = par[depths[i].get(j)];
                    group[cur] = group[p];
                    unused.remove(group[p]);
                }
                for (int node : depths[i]) {
                    if (group[node]==group[par[node]]) {
                        group[node] = unused.pollFirst();
                    }
                }
            }
            int ans = 0;
            for (int i=0;i<N;i++) {
                ans = Math.max(ans, Math.max(depths[i].size(), adj[i].size()+(i==0?1:0)));
            }
            pw.println(ans);
            Group [] g = new Group[ans];
            for (int i=0;i<ans;i++) g[i] = new Group();
            for (int i=0;i<N;i++) {
                g[group[i]].add(i+1);
            }
            for (Group grp : g) pw.println(grp);
        }
        pw.close();
        br.close();
    }
    static class Group {
        ArrayList<Integer> elements;
        public Group() {
            elements = new ArrayList<>();
        }
        public void add(int v) {
            elements.add(v);
        }
        public String toString() {
            StringBuilder ret = new StringBuilder();
            ret.append(elements.size());
            for (int ele : elements)
                ret.append(" "+ele);
            return ret.toString();
        }
    }
}
