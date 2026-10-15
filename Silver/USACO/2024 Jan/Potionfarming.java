import java.util.*;
import java.io.*;

public class Potionfarming {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        ArrayList<Integer> potions = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) potions.add(Integer.parseInt(st.nextToken())-1);
        int root = 0;
        Node [] a = new Node[N];
        for (int i=0;i<N;i++) {
            a[i] = new Node(i);
        }
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken())-1;
            int two = Integer.parseInt(st.nextToken())-1;
            a[one].adj.add(two);
            a[two].adj.add(one);
        }
        Deque<Integer> q = new ArrayDeque<>();
        Deque<Integer> dq = new ArrayDeque<>();
        TreeSet<Integer> v = new TreeSet<>();
        TreeSet<Integer> dv = new TreeSet<>();
        q.add(root);
        a[0].depth = 0;
        v.add(0);
        int leaf = 0;
        while (!q.isEmpty()) {
            int c = q.poll();
            for (int x : a[c].adj) {
                if (!v.contains(x)) {
                    a[c].children.add(x);
                    a[x].parent = c;
                    a[x].depth = a[c].depth+1;
                    q.add(x);
                    v.add(x);
                }
            }
            if (a[c].children.size()==0) { 
                leaf++; 
                a[c].maxPot = 1;
                dq.add(c);
                dv.add(c);
            }
        }
        v.clear();
        for (int i=0;i<N;i++) a[i].adj.clear();
        while (!dq.isEmpty()) {
            int c = dq.poll();
            if (c!=0) a[a[c].parent].maxPot+=a[c].maxPot;
            if (c!=0) a[a[c].parent].children.remove(c);
            if (c!=0 && a[a[c].parent].children.size()==0) {
                dq.add(a[c].parent);
                dv.add(a[c].parent);
            }
            a[c].remPot = a[c].maxPot;
        }
        ArrayList<Potion> p = new ArrayList<>();
        TreeSet<Integer> queries = new TreeSet<>();
        for (int i=0;i<leaf;i++) {
            p.add(new Potion(potions.get(i), a[potions.get(i)]));
            queries.add(potions.get(i));
        }
        Collections.sort(p);
        int ans = 0;
        for (int i=0;i<leaf;i++) {
            Potion curr = p.get(i);
            if (a[curr.num].remPot<=0) continue;
            TreeSet<Integer> cv = new TreeSet<>();
            int c = curr.num;
            while (c!=0) {
                cv.add(c);
                c = a[c].parent;
                if (queries.contains(c)) break;
                if (a[c].pareff!=-1) {c = a[c].pareff; break;}
            }
            for (int x : cv) 
                a[x].pareff = c;
            a[curr.num].remPot--;
            if ((i==leaf-1 || p.get(i+1).num!=curr.num || a[curr.num].remPot==0) && curr.num!=0) 
                a[a[curr.num].pareff].remPot+=a[curr.num].remPot-a[curr.num].maxPot;
            ans++;
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    static class Node {
        int index, depth, remPot, maxPot, parent, pareff;
        TreeSet<Integer> adj, children;
        public Node(int i) {
            index = i;
            adj = new TreeSet<>();
            children = new TreeSet<>();
            pareff = -1;
        }
    }
    static class Potion implements Comparable<Potion> {
        int num;
        Node n;
        public Potion(int i, Node x) {
            num = i;
            n = x;
        }
        public int compareTo(Potion p) {
            if (p.n.depth!=n.depth) return Integer.compare(p.n.depth, n.depth);
            else return Integer.compare(num, p.num);
        }
    }
}