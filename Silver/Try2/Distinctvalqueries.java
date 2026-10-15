import java.util.*;
import java.io.*;

public class Distinctvalqueries {
    static class Fenwick {
        int [] T;
        public Fenwick(int L) {
            T = new int[L+1];
        }
        public int sum(int i) {
            int ans = 0;i++;
            while (i>0) {
                ans+=T[i];
                i -= i&-i;
            }
            return ans;
        }
        public void add(int i, int k) {
            i++;
            while (i<T.length) {
                T[i]+=k;
                i += i&-i;
            }
        }
    }
    static class Query {
        int l, r, n, ans;
        public Query(String a, String b, int c) {
            l = Integer.parseInt(a)-1;
            r = Integer.parseInt(b)-1;
            n = c;
        }
    }
    static class N implements Comparator<Query> {
        public int compare(Query q1, Query q2) {
            return Integer.compare(q1.n, q2.n);
        }
    }
    static class S implements Comparator<Query> {
        public int compare(Query q1, Query q2) {
            return Integer.compare(q2.l, q1.l);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int [] arr = new int[Integer.parseInt(st.nextToken())];
        Query [] q = new Query[Integer.parseInt(st.nextToken())];
        HashMap<Integer, Integer> cc = new HashMap<>();
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<arr.length;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            cc.put(arr[i], i+1);
        }
        for (int i=0;i<arr.length;i++) {
            arr[i] = cc.get(arr[i]);
        }
        //pw.println(Arrays.toString(arr));
        for (int i=0;i<q.length;i++) {
            st = new StringTokenizer(br.readLine());
            q[i] = new Query(st.nextToken(), st.nextToken(), i);
        }
        br.close();
        Arrays.sort(q, new S());
        Fenwick fenwick = new Fenwick(arr.length);
        int [] numbers = new int[arr.length+1];
        Arrays.fill(numbers, -1);
        int ind = arr.length - 1;
        for (int i=0;i<q.length;i++) {
            while (ind>=q[i].l) {
                int ogval = numbers[arr[ind]];
                numbers[arr[ind]] = ind;
                if (ogval>-1) fenwick.add(ogval, -1);
                fenwick.add(ind, 1);
                ind--;
            }
            q[i].ans = fenwick.sum(q[i].r);
        }
        Arrays.sort(q, new N());
        for (int i=0;i<q.length;i++) {
            pw.println(q[i].ans);
        }
        pw.close();
    }
}