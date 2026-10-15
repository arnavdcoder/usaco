import java.util.*;
import java.io.*;

public class Test2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        //System.out.println(6^10);
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long M = Integer.parseInt(st.nextToken());
            long ans = 0;
            String Nbin = toBinary(N);
            //System.out.println(f(2*N, Nbin, M));
            for (long i=1;i<=Math.min(N, M);i++) {
                long val = (long)N^i;
                if (val%N==0 || val%i==0) {
                    ans++;
                }
            }
            if (M>N) ans+=bs(M, N, Nbin)-1;
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static long bs(long M, int N, String Nbin) {
        long hi = M/N + 1;
        long lo = 1;
        while (lo < hi) {
			long mid = lo + (hi - lo + 1) / 2;
			if (f(mid*N, Nbin, M)) {
				lo = mid;
			} else {
				hi = mid - 1;
			}
		}
		return lo;
    }
    public static boolean f(long mid, String NBin, long M) {
        String midBin = toBinary(mid);
        String res = "";
        for (int i=0;i<midBin.length();i++) {
            int Nindex = NBin.length()+i-midBin.length();
            if (Nindex>=0) {
                if (NBin.charAt(Nindex)==midBin.charAt(i)) {res+="0";}
                else {res+="1";}
            } else {res+=midBin.charAt(i);}
        }
        return toInt(res)<=M;
    }
    public static String toBinary(long x) {
        String toReturn = "";
        int start = (int)(Math.log10(x)/Math.log10(2));
        long save = x;
        while (x>0) {
            long pow = (long)Math.pow(2, start);
            if (x>=pow) {
                x-=pow;
                toReturn+="1";
            } else {
                toReturn+="0";
            }
            start--;
        }
        while (save%2==0) {
            toReturn+="0";
            save/=2;
        }
        return toReturn;
    }
    public static long toInt(String S) {
        long toReturn= 0;
        for (int i=1;i<=S.length();i++) {
            toReturn+=Math.pow(2, S.length()-i)*(S.charAt(i-1)-'0');
        }
        return toReturn;
    }
}