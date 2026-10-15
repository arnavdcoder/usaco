import java.util.*;
import java.io.*;

public class Vocab {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Node [] a = new Node[N+1];
        TreeSet<Integer> leaf = new TreeSet<>();
        for (int i=0;i<N+1;i++) {
            a[i] = new Node(i);
            leaf.add(i);
            if (i==0) {
                a[i].dep = 0;
                a[i].par = -1; //0
                continue;
            }
            a[i].par = Integer.parseInt(st.nextToken());
            leaf.remove(a[i].par);
            a[a[i].par].max = 0;
            a[a[i].par].cs.add(i);
            a[i].dep = a[a[i].par].dep+1;
        }
        ArrayDeque<Integer> bfs = new ArrayDeque<>();
        int numChildren = leaf.size();
        bfs.addAll(leaf);
        boolean [] v = new boolean[N+1];
        while (!bfs.isEmpty()) {
            int cur = bfs.poll();
            v[cur] = true;
            if (cur==0) break;
            boolean move = true;
            a[a[cur].par].max = 0;
            for (int c : a[a[cur].par].cs) {
                if (!v[c]) {move = false; break;}
                a[a[cur].par].max+=a[c].max;
            }
            if (move) {
                bfs.add(a[cur].par);
                v[a[cur].par] = true;
            }
        }
        long ans = 0;
        for (int i=0;i<numChildren-1;i++) {
            int current = Integer.parseInt(br.readLine());
            int cur = current;
            while (a[cur].max<=a[current].max) {
                cur = a[cur].par;
            }
            while (a[cur].isDone() && cur!=0) {
                current = cur;
                a[cur].cur++;// = a[cur].max;
                while (a[cur].max<=a[current].max && cur!=0) {
                    cur = a[cur].par;
                    a[cur].cur+=a[current].cur;
                }
                a[cur].cur--;
            }
            a[cur].cur++;
            pw.println(a[cur].dep+1);
        }
        br.readLine();
        pw.println(0);
        pw.close();
    }
}
class Node {
    int i;
    TreeSet<Integer> cs;
    int par;
    int dep;
    int max;
    int cur;
    public Node(int x) {
        i = x;
        cs = new TreeSet<>();
        cur = 0;
        max = 1;
    }
    public boolean isDone() {
        return max-cur<=1;
    }
}