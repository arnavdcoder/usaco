import java.util.*;
import java.io.*;

public class Wiztour {
    static class Node {
        int id;
        Set<Integer> adj;
        public Node(int i) {
            id = i;
            adj = new TreeSet<>();
        }
        public void add(int k) {
            adj.add(k);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Node [] nodes = new Node[N];
        for (int i=0;i<N;i++) nodes[i] = new Node(i);
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            nodes[a].add(b);
            nodes[b].add(a);
        }
        br.close();
        TreeSet<Integer> evens = new TreeSet<>();
        TreeSet<Integer> odds = new TreeSet<>();
        for (int i=0;i<N;i++) {
            if (nodes[i].adj.size()%2==0) {
                evens.add(i);
            } else odds.add(i);
        }
        StringBuilder cons = new StringBuilder();
        int ans = 0;
        while (!evens.isEmpty() || !odds.isEmpty()) {
            int cur = !evens.isEmpty()?evens.pollFirst():odds.pollFirst();
            boolean pair = true;
            int past = -1;
            for (int nei : nodes[cur].adj) {
                pair = !pair;
                if (pair) {
                    cons.append((past+1) + " " + (cur+1) + " " + (nei+1)+"\n");
                    ans++;
                    nodes[nei].adj.remove(cur);
                    nodes[past].adj.remove(cur);
                    if (nodes[nei].adj.size()%2==0) {
                        odds.remove(nei);
                        evens.add(nei);
                    } else {
                        odds.add(nei);
                        evens.remove(nei);
                    }
                    if (nodes[past].adj.size()%2==0) {
                        odds.remove(past);
                        evens.add(past);
                    } else {
                        odds.add(past);
                        evens.remove(past);
                    }
                } else {
                    past = nei;
                }
            }
        }
        pw.println(ans);
        pw.print(cons);
        pw.close();
    }
}
