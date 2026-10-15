import java.util.*;
import java.io.*;

public class Twoplatforms {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long k = Long.parseLong(st.nextToken());
            int [] arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
            br.readLine();
            Arrays.sort(arr);
            int numdist = 0;
            for (int i=0;i<N;i++) {
                if (i==0 || arr[i]!=arr[i-1]) numdist++;
            }
            int [][] x = new int[2][numdist];
            int ind = -1;
            for (int i=0;i<N;i++) {
                if (i==0 || arr[i]!=arr[i-1]) {
                    x[0][++ind] = arr[i];
                }
                x[1][ind]++;
            }
            N = numdist;
            int [] eat = new int[N];
            int r, l = r = 0;
            int size = 0;
            while (r<N) {
                size+=x[1][r];
                while (x[0][r]-x[0][l]>k) {
                    size-=x[1][l++];
                }
                eat[r++] = size;
            }
            int [] sat = new int[N];
            l = r = 0;
            size = x[1][r];
            while (l<N) {
                while (r<N-1 && x[0][r+1]-x[0][l]<=k) {
                    size+=x[1][++r];
                }
                sat[l] = size;
                size-=x[1][l++];
            }
            //pw.println(Arrays.toString(sat));
            //pw.println(Arrays.toString(eat));
            int [] saft = new int[N];
            for (int i=N-2;i>=0;i--) {
                saft[i] = Math.max(saft[i+1], sat[i+1]);
            }
            //pw.println(Arrays.toString(saft));
            int ans = 0;
            for (int i=0;i<N;i++) {
                ans = Math.max(ans, eat[i]+saft[i]);
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
