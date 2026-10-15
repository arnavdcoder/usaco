import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] a;
        TreeSet<Integer> set = new TreeSet<Integer>();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int p = Integer.parseInt(st.nextToken());
            a = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=N-1;i>-1;i--) {
                a[i] = Integer.parseInt(st.nextToken());
                set.add(a[i]);
            }
            if (set.size()==p) pw.println(0);
            else {
                int lo = 1;
                int hi = p-1;
                int ans = 0;
                while (lo<=hi) {
                    int mid = (lo+hi)/2;
                    if (f(a, N, p, set, mid)) {
                        hi = mid - 1;
                        ans = mid;
                    } else lo = mid + 1;
                }
                pw.println(ans);
            }
            set.clear();
        }
        pw.close();
        br.close();
    }
    public static boolean f(int [] a, int N, int p, TreeSet<Integer> s, int ans) {
        TreeSet<Integer> c = new TreeSet<Integer>();
        int beg = a[0];
        int end = a[0]+ans;
        if (end>=p) end-=p;
        if (beg>end) {
            for (int x : s) 
                if (x<beg && x>end) c.add(x);
            boolean carryOver = true;
            int toAdd = ans;
            int ind = 0;
            while (ind<N && carryOver) {
                carryOver = false;
                int num = a[ind]+toAdd;
                if (num>=p) {
                    carryOver = true;
                    num-=p;
                    toAdd = 1;
                    ind++;
                }
                if (num<beg && num>end) c.add(num);
            }
            if (ind==N && 1<beg && 1>end) c.add(1);
        }
        else {
            for (int x : s) 
                if (x<beg || x>end) c.add(x);
                boolean carryOver = true;
                int toAdd = ans;
                int ind = 0;
                while (ind<N && carryOver) {
                    carryOver = false;
                    int num = a[ind]+toAdd;
                    if (num>=p) {
                        carryOver = true;
                        num-=p;
                        toAdd = 1;
                        ind++;
                    }
                    if (num<beg || num>end) c.add(num);
                }
                if (ind==N && (1<beg || 1>end)) c.add(1);
        }
        return c.size()>=p-1-ans;
    }
}