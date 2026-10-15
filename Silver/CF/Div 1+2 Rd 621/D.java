import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw =new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N, M, K;
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        st =new StringTokenizer(br.readLine());
        //int [] k = new int[K];
        ArrayList<Integer> k = new ArrayList<>();
        Node [] a = new Node[N];
        for (int i=0;i<K;i++) {
            k.add(Integer.parseInt(st.nextToken())-1);
            a[i] = new Node(i);
        }
        for (int i = K;i<N;i++) a[i] = new Node(i);
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken())-1;
            int two = Integer.parseInt(st.nextToken())-1;
            a[one].n.add(two);
            a[two].n.add(one);
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.add(0);
        a[0].d1 = 0;
        a[N-1].dn = 0;
        TreeSet<Integer> v = new TreeSet<Integer>();
        v.add(0);
        while (q.size()>0) {
            int curr = q.poll();
            for (int x : a[curr].n) {
                if (!v.contains(x)) {
                    q.add(x);
                    v.add(x);
                    a[x].d1 = a[curr].d1+1;
                }
            }
        }
        v.clear();
        v.add(N-1);
        q.add(N-1);
        while (q.size()>0) {
            int curr = q.poll();
            for (int x : a[curr].n) {
                if (!v.contains(x)) {
                    q.add(x);
                    v.add(x);
                    a[x].dn = a[curr].dn+1;
                }
            }
        }
        //for (Node b : a) pw.println(b.toString());
        Collections.sort(k, Comparator.comparing((i)->a[i].d1-a[i].dn));
        //pw.println(k.size());
        int [] suffix = new int[K];
        for (int i=K-2;i>=0;i--) {
            //System.out.println(i);
            suffix[i] = Math.max(suffix[i+1], a[k.get(i+1)].dn);
            
        }
        int max = 0;
        for (int i=0;i<K-1;i++) {
            max = Math.max(a[k.get(i)].d1+suffix[i], max);
        }
        max = Math.min(max+1, a[0].dn);
        pw.println(max);
        //for (int x : k) pw.println(a[x].toString());
        //pw.println(Arrays.toString(suffix));
        pw.close();
    }
}
class Node {
    int ind;
    TreeSet<Integer> n;
    int d1, dn;
    public Node(int i) {
        ind = i;
        n = new TreeSet<>();
    }
    public String toString() {
        return "Ind: " + (ind+1) + " | D1: " + d1 + " | Dn: " + dn;
    }
}