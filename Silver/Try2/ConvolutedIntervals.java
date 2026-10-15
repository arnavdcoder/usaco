import java.util.*;
import java.io.*;

public class ConvolutedIntervals {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int [] a = new int[M+1];
        int [] b = new int[M+1];
        long [] k = new long[2*M+2];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            int beg = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            a[beg]++; b[end]++;
        }
        for (int i=0;i<a.length;i++) {
            for (int j=0;j<a.length;j++) {
                k[i+j] += (long)a[i]*a[j];
            }
        }
        for (int i=0;i<b.length;i++) {
            for (int j=0;j<b.length;j++) {
                k[i+j+1] -= (long)b[i]*b[j];
            }
        }
        pw.println(k[0]);
        for (int i=1;i<k.length-1;i++) {
            k[i]+=k[i-1];
            pw.println(k[i]);
        }
        pw.close();
        br.close();
    }
}