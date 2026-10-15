import java.util.*;
import java.io.*;

public class P4 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int []a = new int[N];
            for (int i=0;i<N;i++) a[i] = Integer.parseInt(st.nextToken());
            TreeSet<Integer> bad = new TreeSet<>();
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                int ind = Integer.parseInt(st.nextToken())-1;
                int val = Integer.parseInt(st.nextToken());
                a[ind] = val;
                if (ind<N-1 && a[ind]>=a[ind+1]) {
                    bad.add(ind);
                } else bad.remove(ind);
                if (ind>0 && a[ind]<=a[ind-1]) {
                    bad.add(ind-1);
                } else bad.remove(ind-1);
                if (bad.size()==0) {
                    if (K+N-2<=a[N-1]-a[0]-1) pw.println("yes");
                    else pw.println("no");
                } else pw.println("no");
            }
        }
        pw.close();
        br.close();
    }
}