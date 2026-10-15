import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int [] arr = new int[N];
            int [] freq = new int[N+1];
            int mex = 0;
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
                freq[arr[i]]++;
            }
            while (mex<N+1 && freq[mex]>0) {
                mex++;
            }
            pw.println(Math.min(mex, K-1));
        }
        pw.close();
        br.close();
    }
}