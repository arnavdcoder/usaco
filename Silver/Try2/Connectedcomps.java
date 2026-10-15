import java.util.*;
import java.io.*;

public class Connectedcomps {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Set<Integer>[] adj = new HashSet[N];
        for (int i=0;i<N;i++)
            adj[i] = new HashSet<>();
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            adj[a].add(b);
            adj[b].add(a);
        }
        ArrayList<Integer> ccs = new ArrayList<>();
        TreeSet<Integer> unvis = new TreeSet<>();
        for (int i=0;i<N;i++) unvis.add(i);
        for (int i=0;i<N;i++) {
            if (!unvis.remove(i)) continue;
            int size = 0;
            Queue<Integer> q = new LinkedList<>();
            q.add(i);
            while (!q.isEmpty()) {
                int cur = q.poll();
                size++;
                ArrayList<Integer> toRemove = new ArrayList<>();
                for (int nei : unvis) {
                    if (adj[cur].contains(nei)) continue;
                    toRemove.add(nei);
                    q.add(nei);
                }
                unvis.removeAll(toRemove);
            }
            ccs.add(size);
        }
        Collections.sort(ccs);
        pw.println(ccs.size());
        StringBuilder str = new StringBuilder();
        str.append(ccs.get(0));
        for (int i=1;i<ccs.size();i++)
            str.append(" "+ccs.get(i));
        pw.println(str);
        pw.close();
        br.close();
    }
}
