import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        long [] a, b;
        StringTokenizer st, st1;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            a = new long[N];
            b = new long[N];
            TreeSet<Long> p = new TreeSet<Long>();
            for (int i=0;i<N;i++) {
                a[i] = Long.parseLong(st.nextToken());
                b[i] = Long.parseLong(st1.nextToken());
                p.add(a[i]);
                p.add(b[i]);
            }
            Arrays.sort(a);
            Arrays.sort(b);
            int apt = 0;
            int bpt = 0;
            long ans = 0;
            while (p.size()>0) {
                long price = p.pollFirst();
                while (apt<N && price>a[apt]) apt++;
                while (bpt<N && price>b[bpt]) bpt++;
                if (apt-bpt<=K) ans = Math.max(ans, price*(N-bpt));
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}