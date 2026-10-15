import java.util.*;
import java.io.*;

public class Justgreen {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [][] cien = new int[N][N+1],uno = new int[N][N+1];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j=0;j<N;j++) {
                int item = Integer.parseInt(st.nextToken());
                if (item>100) cien[i][j+1] = uno[i][j+1] = 1;
                else if (item==100) cien[i][j+1] = 1;
                cien[i][j+1]+=cien[i][j];
                uno[i][j+1]+=uno[i][j];
            }
        }
        long ans100 = 0;
        for (int i=0;i<N;i++) {
            for (int j=i;j<N;j++) {
                int [] arr = new int[N];
                for (int k=0;k<N;k++)
                    arr[k] = (cien[k][j+1]-cien[k][i]==j-i+1)?1:0;
                ans100+=pics(arr);
            }
        }
        long ans101 = 0;
        for (int i=0;i<N;i++) {
            for (int j=i;j<N;j++) {
                int [] arr = new int[N];
                for (int k=0;k<N;k++)
                    arr[k] = (uno[k][j+1]-uno[k][i]==j-i+1)?1:0;
                ans101+=pics(arr);
            }
        }
        pw.println(ans100-ans101);
        pw.close();
        br.close();
    }
    public static long pics(int [] arr) {
        long ans = 0;
        int run = 0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i]==1) ans+=++run;
            else run=0;
        }
        return ans;
    }
}