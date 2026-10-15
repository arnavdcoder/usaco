import java.util.*;
import java.io.*;

public class Mooclear {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            List<Edge>[] adj = new ArrayList[N];
            long [] l = new long[N];
            long [] r = new long[N];
            ArrayList<Integer> fixedNodes = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) l[i] = Long.parseLong(st.nextToken());
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                r[i] = Long.parseLong(st.nextToken());
                adj[i] = new ArrayList<>();
            }
            boolean [] v = new boolean[N];
            long [] a = new long[N];
            boolean pos = true;
            int ans = 0;
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                int p = Integer.parseInt(st.nextToken())-1;
                int q = Integer.parseInt(st.nextToken())-1;
                long s = Long.parseLong(st.nextToken());
                Edge e = new Edge(p, q, s);
                if (p==q) {
                    long ai = s/2;
                    if (s%2==1 || v[p] && a[p]!=ai) {
                        pos = false;
                    } else if (!v[p]) {
                        a[p] = ai;
                        v[p] = true;
                        fixedNodes.add(p);
                        if (a[p]>=l[p] && a[p]<=r[p]) ans++;
                    }
                } else {
                    adj[p].add(e);
                    adj[q].add(e);
                }
            }
            if (!pos) {
                pw.println(-1);
                continue;
            }
            for (int fixed : fixedNodes) {
                Queue<Integer> q = new ArrayDeque<>();
                q.add(fixed);
                while (!q.isEmpty()) {
                    int cur = q.poll();
                    for (Edge e : adj[cur]) {
                        int to = e.next(cur);
                        if (v[to]) {
                            if (a[to]!=e.z-a[cur]) {
                                pos = false;
                                break;
                            }
                        } else {
                            a[to] = e.z - a[cur];
                            v[to] = true;
                            q.add(to);
                            if (a[to]>=l[to] && a[to]<=r[to]) ans++;
                        }
                    }
                    if (!pos) break;
                }
                if (!pos) break;
            }
            if (!pos) {
                pw.println(-1);
                continue;
            }
            for (int i=0;i<N;i++) {
                if (v[i]) continue;
                int [] vis = new int[N];
                //Cycle Check
                ArrayList<Edge> cyclic = cycle(i, -1, adj, vis);
                if (cyclic.size()>0) {
                    long sum = 0;
                    for (Edge e : cyclic) sum+=e.z;
                    if (sum%2==1) {
                        pos = false;
                        break;
                    }
                    sum/=2;
                    for (int j=1;j<cyclic.size();j+=2) sum-=cyclic.get(j).z;
                    Edge first = cyclic.get(0);
                    Edge second = cyclic.get(1);
                    int unique = (first.u==second.u || first.u==second.v)?first.v:first.u;
                    a[unique] = sum;
                    i = unique;
                }
                //Finish
                v[i] = true;
                ArrayList<Pair> prefix = new ArrayList<>();
                boolean flexible = true;
                int curans = 0;
                Queue<int[]> q = new ArrayDeque<>();
                q.add(new int[]{i, 1});
                while (!q.isEmpty()) {
                    int[] current = q.poll();
                    int cur = current[0];
                    int dir = current[1];
                    int vcnt = 0;
                    for (Edge e : adj[cur]) {
                        int to = e.next(cur);
                        if (v[to]) {
                            vcnt++;
                            if (a[to]!=e.z-a[cur]) {
                                pos = false;
                                break;
                            }
                        } else {
                            a[to] = e.z - a[cur];
                            v[to] = true;
                            q.add(new int[]{to, -1*dir});
                            if (a[to]>=l[to] && a[to]<=r[to]) curans++;
                        }
                    }
                    if (vcnt>1) flexible = false;
                    if (!pos) break;
                    if (flexible) {
                        if (dir==1) {
                            prefix.add(new Pair(l[cur]-a[cur], 1));
                            prefix.add(new Pair(r[cur]-a[cur]+1, -1));
                        } else {
                            prefix.add(new Pair(a[cur]-l[cur]+1, -1));
                            prefix.add(new Pair(a[cur]-r[cur], 1));
                        }
                    }
                }
                if (!pos) break;
                int maxdelta = 0;
                if (flexible) {
                    Collections.sort(prefix);
                    int delta = 0;
                    for (int j=0;j<prefix.size();) {
                        long curpos = prefix.get(j).ind;
                        delta+=prefix.get(j++).inc;
                        while (j<prefix.size() && prefix.get(j).ind==curpos) {
                            delta+=prefix.get(j++).inc;
                        }
                        maxdelta = Math.max(delta, maxdelta);
                    }
                }
                ans+=(curans+maxdelta);
            }
            if (!pos) {
                pw.println(-1);
                continue;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static ArrayList<Edge> cycle(int node, int par, List<Edge>[] adj, int[] v) {
        if (par==-1) v[node] = 1;
        else v[node] = v[par]==1?2:1;
        ArrayList<Edge> cyclic = new ArrayList<>();
        for (Edge e : adj[node]) {
            int to = e.next(node);
            if (to==par) continue;
            if (v[to]>0) {
                //Cycle Detected
                if (v[to]==v[node]) {
                    //odd length
                    cyclic.add(e);
                    return cyclic;
                } else continue;
            }
            ArrayList<Edge> received = cycle(to, node, adj, v);
            if (received.size()>0) {
                cyclic = received;
                cyclic.add(e);
                return cyclic;
            }
        }
        return cyclic;
    }
    static class Edge {
        int u, v;
        long z;
        public Edge(int a, int b, long s) {
            u = a;
            v = b;
            s = z;
        }
        public int next(int node) {
            return (node==u)?v:u;
        }
    }
    static class Pair implements Comparable<Pair> {
        long ind; int inc;
        public Pair(long one, int two) {
            ind = one;
            inc = two;
        }
        public int compareTo(Pair p) {
            return Long.compare(ind, p.ind);
        }
    }
}
