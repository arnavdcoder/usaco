import java.util.*;
import java.io.*;

public class Milkvisits {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("milkvisits.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("milkvisits.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        String types = st.nextToken();
        Node [] a = new Node[N];
        for (int i=0;i<N;i++) {
            a[i] = new Node(i);
            a[i].type(types.charAt(i));
        }
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken())-1;
            int two = Integer.parseInt(st.nextToken())-1;
            a[one].adj.add(two);
            a[two].adj.add(one);
        }
        int cc = 0;
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i=0;i<N;i++) {
            if (a[i].v) continue;
            cc++;
            q.add(i);
            a[i].v();
            while (!q.isEmpty()) {
                int cur = q.poll();
                a[cur].cc = cc;
                for (int x : a[cur].adj) {
                    if (!a[x].v && a[x].h==a[cur].h) {
                        q.add(x);
                        a[x].v();
                    }
                }
            }
        }
        String ans = "";
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken())-1;
            int e = Integer.parseInt(st.nextToken())-1;
            char m = st.nextToken().charAt(0);
            boolean one = a[s].same(m) || a[e].same(m) || a[e].cc!=a[s].cc;
            ans+= one ? "1" : "0";
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
class Node {
    boolean h; //true - H, false - G
    int num;
    int cc;
    boolean v;
    TreeSet<Integer> adj;
    public Node(int i) {
        num = i;
        adj = new TreeSet<>();
        h = true;
        v = false;
    }
    public void type(char c) {
        if (c=='G') h = false;
    }
    public boolean same(char c) {
        return h ? c=='H' : c=='G';
    }
    public void v() {
        v = true;
    }
}