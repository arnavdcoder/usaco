import java.util.*;
import java.io.*;

public class Palindromequeries {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        char[] s = br.readLine().toCharArray();
        int N = s.length;
        int [][] pref = new int[N][N+1];
        //Odd
        for (int i=0;i<N;i++) {
            int left = i; int right = i;
            while (left>=0 && right<N && s[left]==s[right]) {
                pref[left][right]++;
                left--; right++;
            }
        }
        //Even
        for (int i=0;i<N-1;i++) {
            int left = i; int right = i+1;
            while (left>=0 && right<N && s[left]==s[right]) {
                pref[left][right]++;
                left--; right++;
            }
        }
        //Prefix
        for (int i=N-2;i>=0;i--) {
            for (int j=0;j<N+1;j++) {
                pref[i][j]+=pref[i+1][j];
            }
        }
        for (int i=0;i<N;i++) {
            for (int j=1;j<N+1;j++) {
                pref[i][j]+=pref[i][j-1];
            }
        }
        //Queries
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            if (a==0)
                pw.println(pref[a][b]);
            else
                pw.println(pref[a][b]-pref[a][a-1]);
        }
        pw.close();
    }
}