import java.util.*;
import java.io.*;
 
public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        Node [] n;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            n = new Node[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                n[i] = new Node();
                n[i].c = Integer.parseInt(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<K;i++) {
                n[Integer.parseInt(st.nextToken())-1].c = 0;
            }
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                int tot = Integer.parseInt(st.nextToken());
                for (int j=0;j<tot;j++) {
                    int x = Integer.parseInt(st.nextToken())-1;
                    n[i].ns.add(x);
                }
            }
            String S = "";
            for (int i=0;i<N-1;i++) {
                S+=cost(n, i)+" ";
            }
            S+=cost(n, N-1);;
            pw.println(S);
        }
        pw.close();
        br.close();
    }
    public static int cost(Node[] n, int ind) {
        Node x = n[ind];
        if (x.ns.size()>0 && x.c!=0 && !x.v) {
            int inc = 0;
            for (int z : x.ns) {
                inc+=cost(n, z);
            }
            x.c = Math.min(x.c, inc);
        }
        x.v = true;
        return x.c;
    }
}
class Node {
    ArrayList<Integer> ns;
    int c;
    boolean v;
    public Node() {
        this.ns = new ArrayList<Integer>();
        v = false;
    }
}