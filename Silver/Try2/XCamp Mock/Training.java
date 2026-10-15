import java.util.*;
import java.io.*;

public class Training {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long M = Long.parseLong(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            ArrayList<Long> arr = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) arr.add(Long.parseLong(st.nextToken()));
            long ans = 0;
            int b;
            for (b=32;b>=0 && arr.size()>K;b--) {
                long p2 = pow2(b);
                Collections.sort(arr, new Comp(p2));
                long ops = 0;
                for (int i=0;i<K;i++) {
                    long x = arr.get(i);
                    ops+=(x&p2)==p2?0:p2-(x&p2-1);
                    if (ops>M) break;
                }
                if (ops<=M) {
                    ans+=p2;
                    M-=ops;
                    while (arr.size()>K && (arr.get(arr.size()-1)&p2)!=p2) {
                        arr.remove(arr.size()-1);
                    }
                    for (int i=0;i<arr.size();i++) {
                        if ((arr.get(i)&p2)==p2) arr.set(i, arr.get(i)&p2-1);
                        else arr.set(i, 0L);
                    }
                }
            }
            //pw.println(arr + " " + (b+1));
            long [] fin = new long[K];
            for (int i=0;i<K;i++) {
                fin[i] = arr.get(i);
            }
            for (;b>=0;b--) {
                long p2 = pow2(b);
                long ops = 0;
                for (int i=0;i<K;i++) {
                    long x = fin[i];
                    ops+=(x&p2)==p2?0:p2-(x&p2-1);
                    if (ops>M) break;
                }
                if (ops<=M) {
                    ans+=p2;
                    M-=ops;
                    for (int i=0;i<K;i++) {
                        if ((fin[i]&p2)==p2) fin[i] = fin[i]&p2-1;
                        else fin[i] = 0;
                    }
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
    public static long pow2(int p) {
        long ans = 1;
        for (int i=0;i<p;i++) ans*=2;
        return ans;
    }
    public static int logb2(long n) {
        int ans = 0;
        while (n>1) {
            n/=2;
            ans++;
        }
        return ans;
    }
    static class Comp implements Comparator<Long> {
        long p2;
        public Comp(long p2) {
            this.p2 = p2;
        }
        public int compare(Long x, Long y) {
            long xcomp = p2-(x&p2-1);
            long ycomp = p2-(y&p2-1);
            if ((x&p2)>0) xcomp = 0;
            if ((y&p2)>0) ycomp = 0;
            return Long.compare(xcomp, ycomp);
        }
    }
}