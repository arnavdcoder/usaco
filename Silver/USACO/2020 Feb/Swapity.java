import java.util.*;
import java.io.*;

public class Swapity {
    public static void main(String[] args) throws IOException {
        BufferedReader br;// = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("swap.in"));
        PrintWriter pw;// = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("swap.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int [] a = new int[N+1];
        for (int i=1;i<=N;i++) a[i] = i;
        int M = Integer.parseInt(st.nextToken());
        long K = Long.parseLong(st.nextToken());
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken());
            int two = Integer.parseInt(st.nextToken());
            int j = one;
            while (j<two-j+one) {
                int temp = a[j];
                a[j] = a[two-j+one];
                a[two-j+one] = temp;
                j++;
            }
        }
        Node [] x = new Node[N+1];
        for (int i=1;i<=N;i++) x[i] = new Node(i, a[i]);
        ArrayList<Integer> l = new ArrayList<Integer>();
        for (int i=1;i<=N;i++) {
            if (x[i].v) continue;
            int tot = 0;
            int curr = i;
            while (!x[curr].v) {
                tot++;
                x[curr].v = true;
                curr = x[curr].goTo;
            }
            l.add(tot);
        }
        //pw.println(lcm);
        int [] ans = new int[N+1];
        int ind = 0;
        for (int i=1;i<=N;i++) {
            if (ans[i]!=0) continue;
            int og = i;
            int curr = i;
            long Knew = K%l.get(ind);
            for (int j=0;j<Knew;j++) {
                if (x[curr].goTo==curr) break;
                curr = x[curr].goTo;
            }
            for (int j=0;j<l.get(ind);j++) {
                ans[og] = curr;
                curr = x[curr].goTo;
                og = x[og].goTo;
            }
            ind++;
        }
        for (int i=1;i<=N;i++) pw.println(ans[i]);
        pw.close();
        br.close();
    }
}
class Node {
    int num;
    int goTo;
    boolean v;
    public Node(int n, int d) {
        num = n;
        goTo = d;
        v = false;
    }
    public String toString() { return "Num: " + num + " | goTo: " + goTo; }
}