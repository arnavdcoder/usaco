import java.util.*;
import java.io.*;

public class Mooclear2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            long [] r = new long[N];
            long [] l = new long[N];
            List<Edge>[] adj = new ArrayList[N];
            StringTokenizer stl = new StringTokenizer(br.readLine());
            StringTokenizer str = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                l[i] = Long.parseLong(stl.nextToken());
                r[i] = Long.parseLong(str.nextToken());
                adj[i] = new ArrayList<>();
            }
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken())-1;
                int v = Integer.parseInt(st.nextToken())-1;
                long z = Long.parseLong(st.nextToken());
                Edge e = new Edge(u, v, z);
                if (u==v) {
                    adj[v].add(e);
                } else {
                    adj[u].add(e);
                    adj[v].add(e);
                }
            }
            int [] coef = new int[N];
            long [] cst = new long[N];
            long [] val = new long[N];
            boolean [] v = new boolean[N];
            boolean [] valed = new boolean[N];
            boolean [] v2 = new boolean[N];
            boolean pos = true;
            int ans = 0;
            for (int i=0;i<N;i++) {
                if (v[i]) continue;
                v[i] = true;
                coef[i] = 1;
                cst[i] = 0L;
                ArrayDeque<Integer> bfs = new ArrayDeque<>();
                ArrayList<long[]> pairs = new ArrayList<>();
                bfs.add(i);
                boolean flexible = true;
                while (!bfs.isEmpty()) {
                    int cur = bfs.poll();
                    if (flexible) {
                        if (coef[cur]==1) {
                            pairs.add(new long[]{l[cur]-cst[cur], 1L});
                            pairs.add(new long[]{r[cur]-cst[cur]+1, -1L});
                        } else {
                            pairs.add(new long[]{cst[cur]-r[cur], 1L});
                            pairs.add(new long[]{cst[cur]-l[cur]+1, -1L});
                        }
                    }
                    for (Edge e : adj[cur]) {
                        int nxt = e.next(cur);
                        if (nxt==cur) {
                            if ((e.z&1)==1) {
                                pos = false;
                            } else if (!valed[cur] || val[cur]==e.z/2) {
                                val[cur] = e.z/2;
                                valed[cur] = true;
                                flexible = false;
                                val[i] = (val[cur]-cst[cur])*coef[cur];
                                valed[i] = true;
                            } else pos = false;
                        } else {
                            if (v[nxt]) {
                                int sumf = coef[nxt]+coef[cur];
                                long sumc = cst[nxt]+cst[cur];
                                if (sumf==0) {
                                    if (sumc!=e.z) pos = false;
                                } else {
                                    if ((e.z-sumc&1)==1) pos = false;
                                    else {
                                        if (valed[i]) {
                                            if (val[i]!=(e.z-sumc)/sumf) pos = false;
                                        } else {
                                            valed[i] = true;
                                            val[i] = (e.z-sumc)/sumf;
                                            flexible = false;
                                        }
                                    }
                                }
                            } else {
                                v[nxt] = true;
                                bfs.add(nxt);
                                coef[nxt] = -1*coef[cur];
                                cst[nxt] = e.z-cst[cur];
                            }
                        }
                    }
                }
                if (!pos) break;
                if (flexible) {
                    Collections.sort(pairs, (a, b)->Long.compare(a[0], b[0]));
                    int max = 0;
                    int del = 0;
                    for (int j=0;j<pairs.size();) {
                        long curpos = pairs.get(j)[0];
                        while (j<pairs.size() && pairs.get(j)[0]==curpos) {
                            del+=pairs.get(j++)[1];
                        }
                        max = Math.max(max, del);
                    }
                    ans+=max;
                } else {
                    bfs.add(i);
                    if (val[i]>=l[i] && val[i]<=r[i]) ans++;
                    v2[i] = true;
                    while (!bfs.isEmpty()) {
                        int cur = bfs.poll();
                        for (Edge e : adj[cur]) {
                            int nxt = e.next(cur);
                            if (!v2[nxt] && !valed[nxt]) {
                                bfs.add(nxt);
                                val[nxt] = coef[nxt]*val[i]+cst[nxt];
                                v2[nxt] = true;
                                valed[nxt] = true;
                                if (val[nxt]>=l[nxt] && val[nxt]<=r[nxt]) ans++;
                            } else if (valed[nxt] && !v2[nxt]) {
                                if (val[nxt]!=coef[nxt]*val[i]+cst[nxt]) pos = false;
                                else if (val[nxt]>=l[nxt] && val[nxt]<=r[nxt]) ans++;
                                v2[nxt] = true;
                                bfs.add(nxt);
                            }
                        }
                    }
                }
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
    static class Edge {
        int u, v;
        long z;
        public Edge(int a, int b, long s) {
            u = a;
            v = b;
            z = s;
        }
        public int next(int n) {
            return (u==n)?v:u;
        }
    }
}