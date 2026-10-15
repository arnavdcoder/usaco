import java.util.*;
import java.io.*;

public class Snowboots {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("snowboots.in"));
        //br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new FileWriter("snowboots.out"));
        //pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        Node [] a = new Node[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            a[i] = new Node(Integer.parseInt(st.nextToken()));
            a[i].pos = i;
            if (i>0) {
                a[i].prev = a[i-1];
                a[i].prev.nxt = a[i];
            }
        }
        Node bad = new Node(-5);
        a[0].prev = bad;
        a[N-1].nxt = bad;
        Arrays.sort(a);
        Boot [] b = new Boot[B];
        for (int i=0;i<B;i++) {
            st = new StringTokenizer(br.readLine());
            b[i] = new Boot(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            b[i].ind = i;
        }
        Arrays.sort(b);
        int maxDist = 1;
        int ind = 0;
        char [] ans = new char[B];
        //for (Boot x : b) {pw.println(x.toString());}
        //for (Node x : a) {pw.println(x.toString());}
        for (int i=0;i<B;i++) {
            //pw.println(b[i].toString());
            while (ind<N && a[ind].val>b[i].hd) {
                Node c = a[ind];
                if (c.prev!=bad) c.prev.nxt = c.nxt;
                if (c.nxt!=bad) c.nxt.prev = c.prev;
                //pw.println(c.toString());
                if (c.nxt!=bad && c.prev!=bad) maxDist = Math.max(maxDist, c.nxt.pos-c.prev.pos);
                //pw.println(maxDist);
                c = bad;
                ind++;
            }
            ans[b[i].ind] = b[i].a>=maxDist ? '1' : '0';
        }
        for (char x : ans) pw.println(x);
        pw.close();
        br.close();
    }
}
class Node implements Comparable<Node> {
    int val;
    Node nxt;
    Node prev;
    int pos;
    public Node(int v) {
        val = v;
    }
    public int compareTo(Node n) {
        return Integer.compare(n.val, val);
    }
    public String toString() { return "Val: " + val; }
}
class Boot implements Comparable<Boot> {
    int hd, a;
    int ind;
    public Boot(int hd, int a) {
        this.hd = hd;
        this.a = a;
    }
    public int compareTo(Boot B) {
        return Integer.compare(B.hd, hd);
    }
    public String toString() { return "Depth: " + hd + " | Dist: " + a; }
}