import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        Node [] a = new Node[N];
        TreeSet<Integer> set = new TreeSet<Integer>();
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            a[i] = new Node(i);
            a[i].val = Integer.parseInt(st.nextToken());
            set.add(a[i].val);
        }
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.addAll(set);
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken());
            int two = Integer.parseInt(st.nextToken());
            a[one-1].goTo.add(a[two-1]); 
            a[two-1].comeTo.add(a[one-1]);
        }
        int lo = 0;
        int hi = list.size()-1;
        int ans = Integer.MAX_VALUE;
        while (lo<=hi) {
            int mid = (lo+hi)/2;
            if (f(list.get(mid), a, k)) {
                hi = mid-1;
                ans = list.get(mid);
            } else {
                lo = mid+1;
            }
        }
        if (ans==Integer.MAX_VALUE) ans = -1;
        pw.println(ans);
        pw.close();
    }
    public static boolean f(int max, Node [] a, long k) {
        Deque<Pair> s = new ArrayDeque<Pair>();
        boolean [] v = new boolean[a.length];
        for (int i=0;i<a.length;i++) {
            if (a[i].val<=max && !v[i]) {
                boolean [] vis = new boolean[a.length];
                s.push(new Pair(a[i], 1));
                v[i] = true;
                vis[i] = true;
                boolean getOut = false;
                boolean cycle = false;
                while (s.size()>0 && !getOut && !cycle) {
                    Node x = s.pop().x;
                    if (x.goTo.size()>0) {
                        for (Node n : x.goTo) {
                            if (n.val>max) break;
                            s.add(new Pair(n, 1));
                            if (v[n.ind] && !vis[n.ind]) {
                                getOut = true;
                                break;
                            } else if (vis[n.ind]) {
                                cycle = true;
                                break;
                            }
                            v[n.ind] = true;
                            vis[n.ind] = true;
                        }
                    }
                }
                if (cycle) return true;
            }
        }
        //for (int i=0;i<a.length;i++) a[i].reset();
        boolean [] vi = new boolean[a.length];
        long maxDist = 0;
        long [] dist = new long[a.length];
        for (int i=0;i<a.length;i++) {
            if (a[i].val<max && !vi[i]) dfs(dist, a, a[i], max, vi);
            maxDist = Math.max(maxDist, dist[i]);
        }
        //for (int i=0;i<a.length;i++) a[i].reset();
        return maxDist>=k-1;
    }
    public static void dfs(long [] dist, Node [] a, Node start, int max, boolean [] vi) {
        if (start.v) return;
        vi[start.ind] = true;
        for (Node n : start.goTo) {
            if (n.val>max) break;
            if (!vi[n.ind]) dfs(dist, a, n, max, vi);
            dist[start.ind] = Math.max(dist[start.ind], dist[n.ind]+1);
        }
        for (Node n : start.comeTo) {
            if (n.val>max) break;
            if (vi[n.ind]) continue;
            dfs(dist, a, n, max, vi);
        }
    }
}

class Node implements Comparable<Node> {
    int ind;
    int val;
    boolean v;
    TreeSet<Node> goTo, comeTo;
    public Node(int i) {
        ind = i;
        goTo = new TreeSet<Node>();
        comeTo = new TreeSet<Node>();
        v = false;
    }
    public int compareTo(Node n) {
        return Integer.compare(val, n.val);
    }
    public boolean equals(Node n) {
        return ind==n.ind;
    }
    public void reset() {
        v = false;
    }
}
class Comp implements Comparator<Node> {
    public int compare(Node a, Node b) {
        return Integer.compare(a.goTo.size(), b.goTo.size());
    }
}
class Pair {
    Node x;
    int d;
    public Pair(Node n, int dist) {
        x = n;
        d = dist;
    }
}