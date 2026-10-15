import java.util.*;
import java.io.*;

public class Treecost {
    static class Node {
        long T, s;
        int d, i, b, p;
        public Node(int i, long v) {
            this.i = i;
            this.s = v;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            Node[] arr = new Node[N];
            List<Integer>[] adj = new ArrayList[N];
            for (int i=0;i<N;i++) {
                arr[i] = new Node(i, Long.parseLong(st.nextToken()));
                adj[i] = new ArrayList<>();
            }
            ArrayList<Integer> leaves = new ArrayList<>();
            for (int i=0;i<N-1;i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj[a].add(b); adj[b].add(a);
            }
            //for (int i=0;i<N;i++) if (adj[i].size()==1) {leaves.add(i);arr[i].d=1;}
            boolean[] v = new boolean[N];
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(0); v[0] = true;
            while (!q.isEmpty()) {
                int cur = q.poll();
                boolean added = false;
                for (int n : adj[cur]) {
                    if (v[n]) continue;
                    v[n] = true;
                    arr[n].p = cur;
                    q.add(n);
                    added = true;
                }
                if (!added) leaves.add(cur);
            }
            q.addAll(leaves);
            long[] ans = new long[N];
            while (!q.isEmpty()) {
                int cur = q.poll();
                arr[arr[cur].p].b++;
                if (arr[cur].p==0 && arr[arr[cur].p].b==adj[arr[cur].p].size()) {
                    q.add(arr[cur].p);
                } else if (arr[cur].p!=0 && arr[arr[cur].p].b==adj[arr[cur].p].size()-1) {
                    q.add(arr[cur].p);
                }
                int[] maxv = new int[]{-1, -1};
                int[] maxd = new int[]{-1, -1};
                for (int n : adj[cur]) {
                    if (n==arr[cur].p) continue;
                    ans[cur]+=ans[n]+arr[n].s;
                    arr[cur].s+=arr[n].s;
                    if (maxv[0]==-1 || arr[n].T+arr[n].s>=arr[maxv[0]].T+arr[maxv[0]].s) {
                        maxv[1] = maxv[0];
                        maxv[0] = n;
                    } else if (maxv[1]==-1 || arr[n].T+arr[n].s>=arr[maxv[1]].T+arr[maxv[1]].s) {
                        maxv[1] = n;
                    }
                    if (maxd[0]==-1 || arr[n].d>=arr[maxd[0]].d) {
                        maxd[1] = maxd[0];
                        maxd[0] = n;
                    } else if (maxd[1]==-1 || arr[n].d>=arr[maxd[1]].d) {
                        maxd[1] = n;
                    }
                }
                arr[cur].T = ans[cur];
                if (maxv[0]==-1 || maxd[0]==-1) continue;
                arr[cur].d = maxd[0]+1;
                if (maxv[0]!=maxd[0]) {
                    ans[cur]+=(arr[maxv[0]].T+arr[maxv[0]].s)*arr[maxd[0]].d;
                } else if (maxv[1]!=-1) {
                    ans[cur]+=Math.max(
                        (arr[maxv[0]].T+arr[maxv[0]].s)*arr[maxd[1]].d,
                        (arr[maxv[1]].T+arr[maxv[1]].s)*arr[maxd[0]].d
                    );
                }
            }
            pw.println(Arrays.toString(ans));
        }
        pw.close();
        br.close();
    }
}
