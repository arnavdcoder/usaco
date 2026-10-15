import java.util.*;
import java.io.*;

public class Ddd {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int L = Integer.parseInt(st.nextToken());
            long S = 0;
            long minOdd = Long.MAX_VALUE;
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<L;i++) {
                long x = Long.parseLong(st.nextToken());
                S+=x;
                if (x%2==1) minOdd = Math.min(minOdd, x); 
            }
            List<List<Integer>> adj = new ArrayList<>(N);
            for (int i=0;i<N;i++) adj.add(new ArrayList<Integer>());
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj.get(a).add(b);
                adj.get(b).add(a);
            }
            int inf = 999999999;
            int [] od = new int[N], ed = new int[N];
            Arrays.fill(od, inf);
            Arrays.fill(ed, inf);
            ed[0] = 0;
            ArrayDeque<int[]> q = new ArrayDeque<>();
            q.add(new int[]{0, 0});
            while (!q.isEmpty()) {
                int [] cur = q.poll();
                int parity = cur[1];
                int node = cur[0];
                for (int child : adj.get(node)) {
                    if (parity==0) {
                        if (ed[node]+1<od[child]) {
                            od[child] = ed[node]+1;
                            q.add(new int[]{child, 1});
                        }
                    } else {
                        if (od[node]+1<ed[child]) {
                            ed[child] = od[node]+1;
                            q.add(new int[]{child, 0});
                        }
                    }
                }
            }
            StringBuilder ans = new StringBuilder();
            if (S%2==0) {
                for (int i=0;i<N;i++) {
                    if ((ed[i]<inf && S>=ed[i]) || (od[i]<inf && minOdd!=Long.MAX_VALUE && S-minOdd>=od[i])) 
                        ans.append(1);
                    else ans.append(0);
                }
            } else {
                for (int i=0;i<N;i++) {
                    if ((od[i]<inf && S>=od[i]) || (ed[i]<inf && minOdd!=Long.MAX_VALUE && S-minOdd>=ed[i])) 
                        ans.append(1);
                    else ans.append(0);
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
}
