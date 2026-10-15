import java.util.*;
import java.io.*;

public class C2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] ps, ns;
        ps = new int[N+1];
        ns = new int[N+1];
        int [] a = new int[N+1];
        long [] p = new long[N+1];
        long [] pref = new long[N+1];
        long [] suf = new long[N+1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=1;i<=N;i++) a[i] = Integer.parseInt(st.nextToken());
        Deque<Pair> s = new ArrayDeque<Pair>();
        for (int i=1;i<=N;i++) {
            while (!s.isEmpty() && a[s.peek().ind]>a[i]) {
                s.pop();
            }
            if (s.isEmpty()) ps[i] = -1;
            else ps[i] = s.peek().ind;
            s.push(new Pair(i, 1));
        }
        s.clear();
        for (int i=N;i>=1;i--) {
            while (!s.isEmpty() && a[s.peek().ind]>a[i]) {
                s.pop();
            }
            if (s.isEmpty()) ns[i] = -1;
            else ns[i] = s.peek().ind;
            s.push(new Pair(i, 1));
        }
        for (int i=1;i<=N;i++) {
            
        }
        int ind = 1;
        for (int i=1;i<=N;i++) {
            if (pref[i]+suf[i]-a[i]>=pref[ind]+suf[ind]-a[ind]) ind = i;
            //System.out.println(pref[i]+suf[i]-a[i]);
        }
        long sum = 0;
        int [] ans = new int[N+1];
        ans[ind] = a[ind];
        for (int i=ind-1;i>=1;i--) {
            if (ns[i]==-1 || ns[i]>ind) ans[i] = a[i];
            else ans[i] = ans[ns[i]];
        }
        for (int i=ind+1;i<=N;i++) {
            if (ps[i]==-1 || ps[i]<ind) ans[i] = a[i];
            else ans[i] = ans[ps[i]];
        }
        String S = "";
        for (int i=1;i<N;i++) {
            S+=ans[i]+" ";
            sum+=ans[i];
        }
        S+=ans[N];
        sum+=ans[N];
        //for (int i=N;i>=0;i--) 
        if (N>1000) pw.println(sum + " " + (pref[ind]+suf[ind]-a[ind]));
        pw.println(S);
        pw.close();
    }
}
class Pair {
    int ind, num;
    public Pair(int i, int n) {
        ind = i;
        num = n;
    }
}