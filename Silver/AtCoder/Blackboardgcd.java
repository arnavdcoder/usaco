import java.util.*;
import java.io.*;

public class Blackboardgcd {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st= new StringTokenizer(br.readLine());
        ArrayList<Long> Arr = new ArrayList<Long>();
        for (int i=0;i<N;i++) {Arr.add(Long.parseLong(st.nextToken()));}
        long ans = 1;
        ans = gcd(Arr, true);
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static long gcd(ArrayList<Long> Arr, boolean canSkip) {
        if (Arr.size()==1) return Arr.get(0);
        if (Arr.size()==2) return Math.max(Arr.get(0), Arr.get(1));
        long res = gcd(Arr.get(0), Arr.get(1));
        if (res==1) {
            long c = Arr.get(0);
            Arr.remove(Arr.get(0));
            long d = Arr.get(0);
            Arr.remove(Arr.get(0));
            canSkip = false;
            long x = gcd(Arr, canSkip);
            //System.out.println("c, d: " + c + ", " + d);
            long a = gcd(x, c); long b = gcd(x, d);
            return Math.max(a, b);
        }
        else {
            long toMult = 1;
            long xres = res;
            for (int i=2;i<Arr.size();i++) {
                xres = gcd(Arr.get(i), res);
                if (xres==1 && canSkip) canSkip=false;
                else res = xres;
            }
            if (canSkip && res!=1) {
                toMult = res;
                int size = Arr.size();
                for (int i=0;i<size;i++) {
                    long use = Arr.remove(0);
                    Arr.add(use/toMult);
                }
                return gcd(Arr, canSkip)*toMult;
            } else return res;
        }
    }
    public static long gcd(long a, long b) {
        if (a==0) return b;
        if (b==0) return a;
        long r = a - (b*Math.floorDiv(a, b));
        if (r==0) return b;
        else return gcd(b, r);
    }
}