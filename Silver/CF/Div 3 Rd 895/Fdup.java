import java.util.*;
import java.io.*;

public class Fdup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st1, st2;
        N [] n;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            n = new N[N+1];
            for (int i=1;i<N+1;i++) { //o(n)
                n[i] = new N(i);
            }
            for (int i=1;i<N+1;i++) { //o(n)
                n[i].goTo = Integer.parseInt(st1.nextToken());
                n[i].cost = Integer.parseInt(st2.nextToken());
                n[n[i].goTo].comeTo.add(i);
            }
            String ans = "";
            Queue<Integer> q = new LinkedList<Integer>();
            for (int i=1;i<N+1;i++) {
                if (n[i].comeTo.size()==0) q.add(i);
            }
            while (q.size()>0) {
                int i = q.poll();
                ans+=i+" ";
                n[n[i].goTo].comeTo.remove((Object)i);
                n[i].processed = true;
                if (n[n[i].goTo].comeTo.size()==0) q.add(n[i].goTo);
            }
            for (int i=1;i<N+1;i++) {
                if (n[i].processed) continue;
                int index = 0;
                int min = Integer.MAX_VALUE;
                boolean [] v = new boolean [N+1];
                int c1 = i;
                while (!v[c1]) {
                    v[c1] = true;
                    if (n[c1].cost<min) {
                        index = c1;
                        min = n[i].cost;
                    }
                    c1 = n[c1].goTo;
                }
                int curr = n[index].goTo;
                while (!n[curr].processed) {
                    n[curr].processed = true;
                    ans+=curr+" ";
                    curr=n[curr].goTo;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class N {
    int num;
    int goTo;
    int cost;
    ArrayList<Integer> comeTo;
    boolean processed;
    public N(int n) {
        this.num = n;
        comeTo = new ArrayList<Integer>();
        processed = false;
    }
}