import java.util.*;
import java.io.*;

public class Shortstatement {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long [] arr = new long[]{a, b};
            Arrays.sort(arr);
            a = arr[0]; b = arr[1];
            long leftmost = 0;
            long pow2 = 1;
            long p = a; long q = b;
            TreeSet<Long> powers = new TreeSet<>();
            while (a>0 || b>0) {
                if ((a&1)==1 & (b&1)==1) {
                    leftmost = pow2;
                    p-=pow2;
                } else if ((a&1)==0 & (b&1)==0) {
                    powers.add(pow2);
                }
                a>>=1;b>>=1;pow2*=2;
            }
            powers.add(pow2);
            a = arr[0]; b = arr[1];
            Long high = powers.higher(leftmost);
            long higher;
            if (high==null)
                higher = -a;
            else higher = high;
            long p1 = higher;
            long p2 = p;
            for (long pow : powers) {
                if (pow<leftmost) p2+=pow;
            }
            if (Math.abs(p1-a)<Math.abs(p2-a))
                p = p1;
            else p = p2;
            pw.println(p+" "+q);
        }
        pw.close();
        br.close();
    }
}
