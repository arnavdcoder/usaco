import java.util.*;

public class TropicalGarden {
    public static void main(String[] args) {
        int N, M, P, Q;
        int [] G;
        int [][]R;
        N = M = 5; P = Q = 2;
        G = new int[]{3, 1};
        R = new int[][]{{1, 0}, {1, 2}, {3, 2}, {1, 3}, {4, 2}};
        count_routes(N, M, P, R, Q, G);
    }
    public static void count_routes(int N, int M, int P, int[][] R, int Q, int [] G) {
        List<Integer>[] adj = new ArrayList[N];
        for (int i=0;i<N;i++) adj[i] = new ArrayList<>();
        int [][] dist = new int[N][4];
        for (int i=0;i<N;i++) Arrays.fill(dist[i], -2);
        dist[P] = new int[]{0, -2, -2, 0};
        for (int i=0;i<M;i++) {
            if (adj[R[i][0]].size()<2) adj[R[i][0]].add(R[i][1]);
            if (adj[R[i][1]].size()<2) adj[R[i][1]].add(R[i][0]);
        }
        for (int j=0;j<2;j++) {
            for (int i=0;i<N;i++) {
                if (dist[i][j]>=0 || adj[i].size()==j) continue;
                int[] state = new int[N];
                state[i] = j;
                dfs(i, state, dist, adj, 0);
            }
        }
        for (int j=0;j<2;j++) {
            for (int i=0;i<N;i++) {
                if (dist[i][j]>=0 || adj[i].size()==j) continue;
                int[] state = new int[N];
                state[i] = j;
                dfs(i, state, dist, adj, 2);
            }
        }
        
    }
    public static int[] cyc(int N, int P, List<Integer>[] adj, int state) {
        int cycle = 0, tfprime = 0, trav = 0;
        boolean [][] v = new boolean[N][2];
        int node = P;
        int ogstate = state;
        while (!v[node][state]) {
            v[node][state] = true;
            if (node==P && state==1-ogstate) {
                tfprime = trav;
            }
            int next = adj[node].get(state);
            if (adj[next].size()==1) {
                state = 0;
                node = next;
            } else {

            }
        }
        return new int[2];
    }
    public static void dfs(int node, int[] state, int [][] dist, List<Integer>[] adj, int add) {
        if (dist[node][state[node]+add]>=0) return;
        dist[node][state[node]+add] = -1;
        int next =  adj[node].get(state[node]);
        int ogstatenode = state[node];
        state[node] = adj[node].size()==1?0:1-state[node];
        int ogstatenext = state[next];
        if (dist[next][state[next]+add]==-2) {
            dfs(next, state, dist, adj, add);  
        } 
        dist[node][ogstatenode+add] = dist[next][ogstatenext+add]==-1?-1:dist[next][ogstatenext+add]+1;
    }
    
}