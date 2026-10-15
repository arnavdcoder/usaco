import java.util.*;
import java.io.*;

public class Hideseek {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int X = Integer.parseInt(st.nextToken())-1;
            List<Integer>[] adj = new ArrayList[N];
            for (int i=0;i<N;i++) adj[i] = new ArrayList<>();
            ArrayList<Integer> cops = new ArrayList<>();
            int [] xdist = new int[N];
            int [] cdist = new int[N];
            int [] par = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<K;i++) {
                int cop = Integer.parseInt(st.nextToken())-1;
                cops.add(cop);
            }
            for (int i=1;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj[a].add(b);
                adj[b].add(a);
            }
            ArrayDeque<Integer> bfs = new ArrayDeque<>();
            bfs.add(X);
            par[X] = -1;
            while (!bfs.isEmpty()) {
                int cur = bfs.poll();
                for (int child : adj[cur]) {
                    if (child == par[cur]) continue;
                    xdist[child] = xdist[cur]+1;
                    par[child] = cur;
                    bfs.add(child);
                }
            }
            Arrays.fill(cdist, 2*N);
            for (int cop : cops) {
                bfs.add(cop);
                par[cop] = -1;
                cdist[cop] = 0;
            }
            while (!bfs.isEmpty()) {
                int cur = bfs.poll();
                for (int child : adj[cur]) {
                    if (child == par[cur]) continue;
                    if (cdist[cur]+1<cdist[child]) {
                        cdist[child] = cdist[cur]+1;
                        par[child] = cur;
                        bfs.add(child);
                    }
                }
            }
            int ans = 0;
            for (int i=0;i<N;i++) {
                if (xdist[i]<cdist[i]) {
                    ans = Math.max(ans, cdist[i]);
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
}