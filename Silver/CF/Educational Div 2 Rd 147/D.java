import java.util.*;
import java.io.*;
public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int n, k, t = Integer.parseInt(br.readLine());
        StringTokenizer st, st1;
        TreeMap<Long, Integer> s = new TreeMap<Long, Integer>();
        Int [] is;
        ArrayList<Int> isn = new ArrayList<Int>();
        for (int u=0;u<t;u++) {
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            k = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            is = new Int[n];
            long ans = Long.MAX_VALUE;
            long len = 0;
            long op = 0;
            for (int i=0;i<n;i++) {
                is[i] = new Int(Integer.parseInt(st.nextToken()), Integer.parseInt(st1.nextToken()));
            }
            for (int i=0;i<n;i++) {
                int start = is[i].l;
                int end = is[i].r;
                i++;
                while (i<n && is[i].r==is[i-1].l) {
                    end = is[i].r;
                    i++;
                }
                i--;
                isn.add(new Int(start, end));
            }
            for (int i=0;i<isn.size();i++) {
                Int cur = isn.get(i);
                if (len<k && len+(cur.r-cur.l+1)>=k) {
                    ans = Math.min(ans, cur.l+k-len-1+(op+1)*2);
                }
                while (s.size()>0 && len+(cur.r-cur.l+1)-s.firstKey()>=k) {
                    op--;
                    len-=s.firstKey();
                    if (s.get(s.firstKey())==1) s.remove(s.firstKey());
                    else s.put(s.firstKey(), s.get(s.firstKey())-1);
                    ans = Math.min(ans, cur.l+k-len-1+(op+1)*2);
                }
                long val = cur.r-cur.l+1;
                if (s.containsKey((val))) s.put(val, s.get(val)+1);
                else s.put(val, 1);
                len+=val;
                op++;
            }
            if (ans==Long.MAX_VALUE) ans = -1;
            pw.println(ans);
            s.clear();
            isn.clear();
        }
        pw.close();
        br.close();
    }
}
class Int {
    int r, l;
    public Int(int s, int e) {
        this.r = s;
        this.l = e;
    }
}