import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            String one = Long.toBinaryString(a);
            String two = Long.toBinaryString(b);
            if (one.length()!=two.length()) {
                int dif = log2(b);
                long i = pow2(dif);
                long j = i+1;
                long k = i-1;
                if (j>b) j-=3;
                pw.println(i + " " + j + " " + k);
            } else {
                int ind = 0;
                long toAdd = 0;
                while (one.charAt(ind)==two.charAt(ind)) {
                    if (one.charAt(ind)=='1') toAdd+=pow2(one.length()-ind-1);
                    ind++;
                }
                long i = toAdd+pow2(one.length()-ind-1);
                long j = i+1;
                long k = i-1;
                if (k<a) k+=3;
                if (j>b) j-=3;
                pw.println(i + " " + j + " " + k);
            }
        }
        pw.close();
    }
    public static int log2(long x) {
        return (int) (Math.log10(x)/Math.log10(2));
    }
    public static long pow2(long x) {
        long toReturn = 1;
        for (int i=0;i<x;i++) toReturn*=2;
        return toReturn;
    }
}