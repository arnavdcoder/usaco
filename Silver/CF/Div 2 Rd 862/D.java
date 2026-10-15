import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        if (N==2) {
            pw.println(1 + " " + 2);
            pw.close();
            return;
        }
        Node[] a = new Node[N];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            a[i] = new Node(i);
        }
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken())-1;
            int two = Integer.parseInt(st.nextToken())-1;
            a[one].cs.add(two);
            a[two].cs.add(one);
        }
        br.close();
        TreeSet<Integer> diams = new TreeSet<>();
        ArrayDeque<Integer> q = new ArrayDeque<>();
        int [] depth1 = new int[N];
        q.add(0);
        depth1[0] = 1;
        int last = 0;
        while (!q.isEmpty()) {
            int cur = q.poll();
            last = cur;
            for (int c : a[cur].cs) {
                if (depth1[c]==0) {
                    q.add(c);
                    depth1[c] = depth1[cur]+1;
                }
            }
        }
        int maxDepth = depth1[last];
        int oglast = last;
        a[oglast].d_to_oglast = 0;
        for (int i=0;i<N;i++) if (depth1[i]==maxDepth) diams.add(i);
        int [] depth2 = new int[N];
        q.add(last);
        depth2[last] = 1;
        while (!q.isEmpty()) {
            int cur = q.poll();
            last = cur;
            for (int c : a[cur].cs) {
                if (depth2[c]==0) {
                    q.add(c);
                    depth2[c] = depth2[cur]+1;
                    a[c].d_to_oglast = a[cur].d_to_oglast+1;
                }
            }
        }
        maxDepth = depth2[last];
        for (int i=0;i<N;i++) if (depth2[i]==maxDepth) diams.add(i);
        for (int l : diams) {
            a[l].d = maxDepth-1;
        }
        diams.clear();
        //oglast and last are endpoints of diameter
        ArrayList<Integer> dians = new ArrayList<>();
        int cur = last;
        while (cur!=oglast) {
            dians.add(cur);
            for (int c : a[cur].cs) {
                if (a[c].d_to_oglast<a[cur].d_to_oglast) {
                    cur = c;
                    break;
                }
            }
        }
        dians.add(oglast);
        int left = 0;
        int right = dians.size()-1;
        while (++left<=(--right)) {
            a[dians.get(left)].d = a[dians.get(left-1)].d-1;
            a[dians.get(right)].d = a[dians.get(right+1)].d-1;
            q.add(dians.get(left));
            if (right!=left) q.add(dians.get(right));
        }
        while (!q.isEmpty()) {
            cur = q.poll();
            for (int c : a[cur].cs) {
                if (a[c].d==0) {
                    a[c].d = a[cur].d+1;
                    q.add(c);
                }
            }
        }
        int [] ans = new int[N+1];
        for (Node n : a) {
            ans[n.d]++;
        }
        //pw.println(Arrays.toString(ans));
        for (int i=N-1;i>=0;i--) {
            ans[i] += ans[i+1];
        }
        String toPrint = "";
        for (int i=1;i<ans.length;i++) {
            ans[i] = N+1-ans[i];
            if (ans[i]>N) ans[i] = N;
            toPrint+=ans[i]+" ";
        }
        pw.println(toPrint);
        pw.close();
    }
}
class Node {
    int ind;
    int d_to_oglast;
    TreeSet<Integer> cs;
    int p;
    int d;
    boolean v;
    public Node(int i) {
        ind = i;
        cs = new TreeSet<>();
        v = false;
    }
    public void v() {
        v = true;
    }
    public boolean leaf() {return cs.size()==0;}
}