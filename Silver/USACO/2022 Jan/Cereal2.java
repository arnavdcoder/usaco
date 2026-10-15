import java.util.*;
import java.io.*;

public class Cereal2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Cow [] edges = new Cow[N];
        Node [] nodes = new Node[M+1];
        for (int i=0;i<M+1;i++) 
            nodes[i] = new Node(i);
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            edges[i] = new Cow(i+1, Integer.parseInt(st.nextToken()), 
                Integer.parseInt(st.nextToken()));
            nodes[edges[i].p1].add(i);
            nodes[edges[i].p2].add(i);
        }
        br.close();
        int answer = 0;
        ArrayDeque<Integer> ans = new ArrayDeque<>();
        boolean [] usededs = new boolean[N];
        boolean [] v = new boolean[M+1];
        for (int i=1;i<M+1;i++) {
            if (v[i]) continue;
            TreeSet<Integer> edsused = new TreeSet<>();
            TreeSet<Integer> noused = new TreeSet<>();
            ArrayDeque<Integer> dfs = new ArrayDeque<>();
            dfs.push(i);
            int cur = i;
            v[cur] = true;
            while (!dfs.isEmpty()) {
                cur = dfs.pop();
                for (int e : nodes[cur].adj) {
                    if (!v[edges[e].next(cur)]) {
                        v[edges[e].next(cur)] = true;
                        dfs.push(edges[e].next(cur));
                        edsused.add(e);
                    } else if (!usededs[e]) {
                        noused.add(e+1);
                    }
                    usededs[e] = true;
                }
            }
            cur = i;
            //boolean [] vis = new boolean[M+1];
            if (noused.size()>0) {
                cur = edges[noused.first()-1].p1;
                ans.add(noused.pollFirst());
                answer++;
            }
            dfs.push(cur);
            answer+=edsused.size();
            //noused.clear();   
            while (!dfs.isEmpty()) {
                cur = dfs.pop();
                for (int e : nodes[cur].adj) {
                    if (edsused.remove(e)) {
                        dfs.push(edges[e].next(cur));
                        //vis[edges[e].next(cur)] = true;
                        ans.add(e+1);
                    }
                }
            }
            ans.addAll(noused);
        }
        //int testAns = 0;
        //TreeSet<Integer> cerealsTaken = new TreeSet<>();
        pw.println(N-answer);
        TreeSet<Integer> used = new TreeSet<>();
        while (!ans.isEmpty()) {
            int val = ans.poll();
            if (used.add(val)) { 
                pw.println(val);
                /*if (!cerealsTaken.contains(edges[val-1].p1)) {
                    testAns++;
                    cerealsTaken.add(edges[val-1].p1);
                } else if (!cerealsTaken.contains(edges[val-1].p2)) {
                    testAns++;
                    cerealsTaken.add(edges[val-1].p2);
                }*/
            }
        }
        //pw.println(N-testAns);
        pw.close();
    }
}
class Node {
    int cereal;
    TreeSet<Integer> adj;
    public Node(int c) {
        cereal = c;
        adj = new TreeSet<>();
    }
    public void add(int c) {
        adj.add(c);
    }
}
class Cow {
    int p1, p2, id;
    public Cow(int i, int one, int two) {
        id = i;
        p1 = one;
        p2 = two;
    }
    public int next(int start) {
        return start==p1 ? p2 : p1;
    }
    public boolean equals(Cow c) {
        return id == c.id;
    }
    public boolean contains(int node) {
        return node==p1 || node==p2;
    }
    public String toString() {
        return p1+" "+p2;
    }
}
    