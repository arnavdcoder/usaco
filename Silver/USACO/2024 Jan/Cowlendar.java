import java.util.*;
import java.io.*;

public class Cowlendar {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        TreeSet<Long> s = new TreeSet<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) s.add(Long.parseLong(st.nextToken()));
        long [] a = new long[s.size()];
        int ind = 0;
        for (long x : s) {
            a[ind] = x;
            ind++;
        }
        TreeSet<Long> tests = new TreeSet<>();
        if (s.size()<=3) {
            pw.println((s.first()/4)*((s.first()/4)+1)/2);
            pw.close();
            return;
        }
        facs(a[1]-a[0], tests);
        facs(a[2]-a[0], tests);
        facs(a[3]-a[0], tests);
        facs(a[2]-a[1], tests);
        facs(a[3]-a[1], tests);
        facs(a[3]-a[2], tests);
        long ans = 0;
        TreeSet<Long> vals = new TreeSet<>();
        for (long l : tests) {
            if (l*4>a[0]) break;
            vals.clear();
            boolean is = true;
            for (int i=0;i<a.length;i++) {
                vals.add(a[i]%l);
                if (vals.size()>3) {
                    is = false;
                    break;
                }
            }
            if (is) ans+=l;
        }
        pw.println(ans);
        pw.close();
    }
    public static void facs(long num, TreeSet<Long> facs) {
        for (long i = 1; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                facs.add(i);
                if (num != i*i) facs.add(num/i);
            }
        }
    }
}