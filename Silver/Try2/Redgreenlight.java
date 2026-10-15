import java.util.*;
import java.io.*;

public class Redgreenlight {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long k = Long.parseLong(st.nextToken());
            int [][] childs = new int[2][N];
            long[] x =new long[N];
            HashMap<Long, Integer> map = new HashMap<>();
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                x[i] = Long.parseLong(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            long[] d = new long[N];
            for (int i=0;i<N;i++) {
                d[i] = Long.parseLong(st.nextToken());
            }
            //0 - Right Neighbors, 1 - Left Neighbors
            Arrays.fill(childs[0], -1);
            for (int i=0;i<N;i++) {
                long quant = (x[i]-d[i])%k;
                if (quant<0) quant+=k;
                Integer val = map.get(quant);
                if (val!=null) {
                    childs[0][val] = i;
                }
                map.put(quant, i);
            }
            map.clear();
            Arrays.fill(childs[1], -1);
            for (int i=N-1;i>-1;i--) {
                long quant = (x[i]+d[i])%k;
                //if (quant<0) quant+=k;
                Integer val = map.get(quant);
                if (val!=null) {
                    childs[1][val] = i;
                }
                map.put(quant, i);
            }
            //pw.println(Arrays.toString(childs[0]));
            //pw.println(Arrays.toString(childs[1]));
            boolean [][] v = new boolean[2][N];
            int [][] ans = new int[2][N];
            for (int i=0;i<N;i++) {
                if (!v[1][i])
                    dfs(i, v, ans, childs, 1);
            }
            //pw.println(Arrays.toString(ans[1]));
            int Q = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            long [][] q = new long[Q][3];
            for (int i=0;i<Q;i++) {
                q[i][0] = Long.parseLong(st.nextToken());
                q[i][1] = i;
            }
            Arrays.sort(q, (a, b)->Long.compare(a[0], b[0]));
            HashMap<Long, ArrayList<Integer>> qmap = new HashMap<>();
            int ind = 0;
            for (int i=0;i<N;i++) {
                while (ind<Q && q[ind][0]<=x[i]) {
                    ArrayList<Integer> val = qmap.get(q[ind][0]%k);
                    if (val==null) {
                        val = new ArrayList<>();
                        qmap.put(q[ind][0]%k, val);
                    }
                    val.add(ind);
                    ind++; 
                }
                long quant = (x[i]-d[i])%k;
                if (quant<0) quant+=k;
                ArrayList<Integer> val = qmap.get(quant);
                if (val!=null) {
                    qmap.remove(quant);
                    for (int idx : val) {
                        q[idx][2] = ans[1][i];
                    }
                }
            }
            for (long pos : qmap.keySet()) {
                ArrayList<Integer> val = qmap.get(pos);
                for (int idx : val) {
                    q[idx][2] = 1;
                }
            }
            Arrays.sort(q, (a, b)->Long.compare(a[1], b[1]));
            for (int i=0;i<Q;i++) {
                pw.println(q[i][2]==-1?"No":"Yes");
            }
        }
        pw.close();
    }
    public static void dfs(int node, boolean[][] v, int[][] ans, int [][] childs, int dir) {
        v[dir][node] = true;
        int next = childs[dir][node];
        if (next==-1) {
            ans[dir][node] = 1;
            return;
        }
        dir = -dir+1;
        if (!v[dir][next]) dfs(next, v, ans, childs, dir);
        dir = -dir+1;
        if (dir==0) {
            int curans = ans[1][next];
            ans[dir][node] = curans==0?-1:curans;
        } else {
            int curans = ans[0][next];
            ans[dir][node] = curans==0?-1:curans;
        }
    }
}