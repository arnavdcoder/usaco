import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [][] a;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            a = new int[n][m];
            for (int i=0;i<n;i++) {
                st = new StringTokenizer(br.readLine());
                for (int j=0;j<m;j++) {
                    a[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            int lo = 1;
            int hi = n;
            int ans = 0;
            while (lo<=hi) {
                int mid = (lo+hi)/2;
                if (bs(mid, a)) {
                    lo = mid+1;
                    ans = mid;
                } else hi = mid - 1;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static boolean bs(int l, int [][] a) {
        for (int i=0;i<=a.length-l;i++) {
            for (int j=0;j<=a[0].length-l;j++) {
                //(i, j) is top left point
                boolean exit = false;
                for (int k=0;k<l;k++) {
                    for (int m=0;m<l;m++) {
                        if (a[i+k][j+m]<l) {
                            exit = true;
                            j+=m;
                            break;
                        }
                    }
                    if (exit) break;
                }
                if (!exit) return true;
            }
        }
        return false;
    }
}