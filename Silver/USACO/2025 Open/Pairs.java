import java.util.*;
import java.io.*;

public class Pairs {
    static class Node {
        long num;
        long cnt;
        boolean v;
        TreeSet<Long> adj = new TreeSet<>();
        public Node(long c, long n) {
            cnt = c;
            num = n;
            adj = new TreeSet<>();
        }
        public void add(long nei) {
            adj.add(nei);
        }
        public boolean usable() {
            return cnt>0;
        }
        public void v() {
            v = true;
        }
        public boolean vis() {
            return v;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        TreeMap<Long, Node> nodes = new TreeMap<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());
        TreeSet<Long> leaves = new TreeSet<>();
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            long count = Long.parseLong(st.nextToken());
            long num = Long.parseLong(st.nextToken());
            nodes.put(num, new Node(count, num));
            long check = A-num;
            if (nodes.containsKey(check)) {
                nodes.get(num).add(check);
                nodes.get(check).add(num);
                if (nodes.get(check).adj.size()==1) leaves.add(check);
                else leaves.remove(check);
            }
            check = B-num;
            if (nodes.containsKey(check)) {
                nodes.get(num).add(check);
                nodes.get(check).add(num);
                if (nodes.get(check).adj.size()==1) leaves.add(check);
                else leaves.remove(check);
            }
            if (nodes.get(num).adj.size()==1) leaves.add(num);
        }
        br.close();
        long ans = 0;
        ArrayDeque<Long> q = new ArrayDeque<>();
        for (long l : leaves) {
            nodes.get(l).v();
            q.add(l);
        }
        while (!q.isEmpty()) {
            Node cur = nodes.get(q.poll());
            for (long nei : cur.adj) {
                Node n = nodes.get(nei);
                if (n.num==cur.num) {
                    ans+=cur.cnt/2;
                    cur.cnt%=2;
                }
                else if (cur.usable() && n.usable()) {
                    long toAdd = Math.min(cur.cnt, n.cnt);
                    ans+=toAdd;
                    cur.cnt-=toAdd;
                    n.cnt-=toAdd;
                }
                if (!n.vis()) {
                    q.add(n.num);
                    n.v();
                }
            }
        }
        for (long key : nodes.keySet()) {
            if (!nodes.get(key).vis()) {
                Node cur = nodes.get(key);
                cur.v();
                q.add(cur.num);
                while (!q.isEmpty()) {
                    cur = nodes.get(q.poll());
                    for (long nei : cur.adj) {
                        Node n = nodes.get(nei);
                        if (cur.usable() && n.usable()) {
                            long toAdd = Math.min(cur.cnt, n.cnt);
                            ans+=toAdd;
                            cur.cnt-=toAdd;
                            n.cnt-=toAdd;
                        }
                        if (!n.vis()) {
                            q.add(n.num);
                            n.v();
                        }
                    }
                }
            }

        }
        pw.println(ans);
        pw.close();
    }
}