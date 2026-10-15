import java.util.*;
import java.io.*;

public class Milksum {
    static class Cow {
        long val;
        int num;
        public Cow(int a, int b) {
            val = a;
            num = b;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Cow[] cows = new Cow[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) 
            cows[i] = new Cow(Integer.parseInt(st.nextToken()), i);
        Arrays.sort(cows);
        int[] indices = new int[N];
        long ans = 0;
        long[] pref = new long[N];
        long[] vals = new long[N];
        for (int i=0;i<N;i++) {
            indices[cows[i].num] = i;
            ans+=(i+1)*cows[i].val;
            if (i>0) pref[i] = cows[i].val+pref[i-1];
            else pref[i] = cows[i].val;
            vals[i] = cows[i].val;
        }
        int Q = Integer.parseInt(st.nextToken());
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int cow = Integer.parseInt(st.nextToken())-1;
            long nuevo = Long.parseLong(st.nextToken());
            cow = indices[cow];
            int nextind = Arrays.binarySearch(vals, nuevo);
            if (nextind<0) nextind = -nextind-1;
        }
    }
}
