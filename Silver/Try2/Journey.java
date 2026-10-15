import java.util.*;
import java.io.*;

public class Journey {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        List<List<Integer>> adj = new ArrayList<List<Integer>>(N);
        double [] prob = new double[N]; prob[0] = 1;
        int [] len = new int[N], leaf = new int[N];
        for (int i=0;i<N;i++)
            adj.add(new ArrayList<Integer>());
        StringTokenizer st;
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            adj.get(a).add(b);
            adj.get(b).add(a);
            if (adj.get(a).size()==1) leaf[a]=1;
            if (adj.get(b).size()==1) leaf[b]=1;
            if (adj.get(a).size()==2) leaf[a]=0;
            if (adj.get(b).size()==2) leaf[b]=0;
        }
        boolean [] v = new boolean[N];
        v[0] = true;
        Queue<Integer> bfs = new LinkedList<>();
        bfs.add(0);
        while (!bfs.isEmpty()) {
            int mult = 0;
            int i = bfs.poll();
            for (int nei : adj.get(i)) {
                if (!v[nei]) {
                    mult++;
                    bfs.add(nei);
                }
            }
            for (int nei : adj.get(i)) {
                if (!v[nei]) {
                    prob[nei] = prob[i] / mult;
                    len[nei] = len[i]+1;
                    v[nei] = true;
                }
            }
        }
        double ans = 0;
        for (int i=0;i<N;i++) {
            if (leaf[i]==1) {
                ans+=(double)len[i]*prob[i];
            }
        }
        pw.println(ans);
        pw.close();
    }
}
