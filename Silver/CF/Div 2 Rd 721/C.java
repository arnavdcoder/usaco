import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        Num [] a;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            a = new Num[Integer.parseInt(br.readLine())];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<a.length;i++) {
                a[i] = new Num(i, Long.parseLong(st.nextToken()));
            }
            Arrays.sort(a);
            long ans = 0;
            for (int i=0;i<a.length;) {
                long val = a[i].val;
                long sum = 0;
                while (i<a.length && a[i].val==val) {
                    ans+=(sum)*(a.length-a[i].ind);
                    sum+=a[i++].ind+1;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Num implements Comparable<Num> {
    long val;
    int ind;
    public Num(int i, long v) {
        val = v;
        ind = i;
    }
    public int compareTo(Num n) {
        if (val!=n.val) return Long.compare(val, n.val);
        else return Integer.compare(ind, n.ind);
    }
}