import java.util.*;
import java.io.*;

public class fjfavop {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long M = Integer.parseInt(st.nextToken());
            long [] arr = new long[N];
            for (int i=0;i<N;i++) {
                arr[i] = Long.parseLong(st.nextToken())%M;
            }
            ArrayList<ImpactPoint> changes = new ArrayList<>();
            if (M%2==0) {
                // num = 5, M = 6
                // 5, 4, 3, 2, 1, 0
                // 1, 2, 3, 2, 1, 0
                // num = 4
                // 4, 3, 2, 1, 0, 5
                // 2, 3, 2, 1, 0, 1
                // num = 0
                // 0, 1, 2, 3, 2, 1
                // num = 3
                // 3, 2, 1, 0, 1, 2
                // num = 2
                // 2, 1, 0, 1, 2, 3
                // num = 1
                // 1, 0, 1, 2, 3, 2
                for (long num : arr) {
                    if (num<=M/2 && num>0) {
                        changes.add(new ImpactPoint(0, -1));
                        changes.add(new ImpactPoint(num, 2));
                        if (num<=M/2-2) {
                            changes.add(new ImpactPoint(num+M/2, -1));
                        }
                    } else {
                        changes.add(new ImpactPoint(0, 1));
                        changes.add(new ImpactPoint((num!=0?num-M/2:M/2), -2));
                        if (num!=M-1 && num!=0) {
                            changes.add(new ImpactPoint(num, 2));
                        }
                    }
                }
            } else {

            }
        }
    }
    static class ImpactPoint implements Comparable<ImpactPoint> {
        long x;
        long d2, d1, d0;
        public ImpactPoint(long a, long b) {
            x = a;
            d2 = b;
        }
        public int compareTo(ImpactPoint i) {
            return Long.compare(x, i.x);
        }
    }
}