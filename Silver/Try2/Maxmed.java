import java.util.*;
import java.io.*;

public class Maxmed {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int [] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        int lo = 1; int hi = N; int add = 0;
        while (lo<hi) {
            int mid = (lo+hi)/2 + add;
            int[] a = new int[N];
            int[] m = new int[N];
            boolean pos = false;
            for (int i=0;i<N;i++) {
                a[i] = (arr[i]<mid)?-1:1;
                if (i>0) a[i]+=a[i-1];
                if (i-k>=0) {
                    m[i] = a[i-k];
                    if (i-k>=1) {
                        m[i] = Math.min(m[i], m[i-1]);
                        if (a[i]-m[i]>0) pos = true;
                    }
                } else if (i-k==-1 && a[i]>0) pos = true;
            }
            add = 0;
            if (pos && lo!=mid) lo = mid;
            else if (pos && lo==mid) add = 1;
            else hi = mid-1;
        }
        pw.println(lo);
        pw.close();
    }
}