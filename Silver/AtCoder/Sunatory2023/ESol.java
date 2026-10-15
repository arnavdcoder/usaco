import java.util.*;
import java.io.*;

public class ESol {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long n = Long.parseLong(st.nextToken());
            long x = Long.parseLong(st.nextToken());
            long k = Long.parseLong(st.nextToken());

            int dn = depth(n);
            int dx = depth(x);
            long ans = 0;

            for (int i = 0; i <= dx; i++) { // i = depth(lca(x, y))
                if (dx - i > k) continue;
                if (i + k - (dx - i) > dn) continue;

                long l, r;
                if (i == dx) {
                    l = x << k;
                    r = (x + 1) << k;
                } else {
                    long z = x >> (dx - i);
                    if (dx - i < k) {
                        l = z * 2 + (~x >> (dx - i - 1) & 1);
                        l <<= (k - (dx - i) - 1);
                        r = l + (1L << (k - (dx - i) - 1));
                    } else {
                        l = z;
                        r = z + 1;
                    }
                }

                if (l > n) continue;
                r = Math.min(r, n + 1);
                ans += r - l;
            }

            pw.println(ans);
        }

        pw.close();
        br.close();
    }

    public static int depth(long n) {
        int d = 0;
        while (true) {
            n >>= 1;
            if (n == 0) break;
            ++d;
        }
        return d;
    }
}
