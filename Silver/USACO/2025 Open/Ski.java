import java.util.*;
import java.io.*;

public class Ski {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Node [] nodes = new Node[N+1];
        nodes[1] = new Node(1, -1, -1, 0);
        for (int i=0;i<N-1;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int par = Integer.parseInt(st.nextToken());
            long dif = Long.parseLong(st.nextToken());
            long enj = Long.parseLong(st.nextToken());
            nodes[i+2] = new Node(i+2, par, dif, enj);
            nodes[par].adj.add(i+2);
        }
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(1);
        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int nei : nodes[cur].adj) {
                nodes[nei].enj+=nodes[cur].enj;
                nodes[nei].dif11 = (TreeMap<Long, Integer>)nodes[cur].dif11.clone();
                nodes[nei].totSize+=nodes[cur].totSize;
                nodes[nei].addCourse();
                q.add(nei);
            }
        }
        ArrayList<TreeMap<Long, Long>> enjoyment = new ArrayList<>();
        for (int c = 0;c<11;c++) {
            TreeMap<Long, Long> map = new TreeMap<>();
            for (int i=1;i<=N;i++) {
                if (nodes[i].dif11.size()>0) {
                    long maxDif = nodes[i].dif11.lastKey();
                    if (map.containsKey(maxDif)) {
                        map.put(maxDif, Math.max(map.get(maxDif), nodes[i].enj));
                    } else map.put(maxDif, nodes[i].enj);
                    nodes[i].remove();
                } else {
                    if (map.containsKey(0L)) {
                        map.put(0L, Math.max(map.get(0L), nodes[i].enj));
                    } else map.put(0L, nodes[i].enj);
                }
            }
            long key = map.firstKey();
            while (map.higherKey(key)!=null) {
                if (map.higherEntry(key).getValue()<=map.get(key)) {
                    map.remove(map.higherKey(key));
                } else key = map.higherKey(key);
            }
            enjoyment.add(map);
        }
        int M = Integer.parseInt(br.readLine());
        for (int i=0;i<M;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long maxDif = Long.parseLong(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            pw.println(enjoyment.get(c).floorEntry(maxDif).getValue());
        }
        pw.close();
    }
    static class Node {
        int wp;
        int par;
        long dif;
        long enj;
        TreeSet<Integer> adj;
        TreeMap<Long, Integer> dif11;
        long totSize;
        public Node(int i, int p, long dif, long enj) {
            wp  =i;
            par = p;
            this.dif  =dif;
            this.enj = enj;
            dif11 = new TreeMap<>();
            adj = new TreeSet<>();
            totSize = 0;
        }
        public void remove() {
            if (dif11.lastEntry().getValue()>1) {
                dif11.put(dif11.lastKey(),
                    dif11.lastEntry().getValue()-1);
            } else dif11.pollLastEntry();
        }
        public void addCourse() {
            if (dif11.containsKey(dif)) {
                dif11.put(dif, dif11.get(dif)+1);
            } else dif11.put(dif, 1);
            totSize++;
            if (totSize>11) {
                if (dif11.firstEntry().getValue()>1) {
                    dif11.put(dif11.firstKey(),
                     dif11.firstEntry().getValue()-1);
                } else dif11.pollFirstEntry();
            }
        }
    }
}
