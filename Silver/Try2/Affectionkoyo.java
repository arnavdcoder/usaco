import java.util.*;
import java.io.*;

public class Affectionkoyo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [][] ans = new int[26][N+1];
        char[] s = br.readLine().toCharArray();
        int Q = Integer.parseInt(br.readLine());
        for (int i=0;i<Q;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            char c = st.nextToken().charAt(0);
            if (ans[c-'a'][l]!=0) {
                pw.println(ans[c-'a'][l]);
                continue;
            }
            int max = 0;
            int left = 0;
            int right = 0;
            int bonus = 0;
            while (right<N) {
                while (right<N && right-left-bonus<l) {
                    if (s[right++]==c) bonus++;
                }
                while (right<N && s[right]==c) {
                    right++; bonus++;
                }
                max = Math.max(right-left, max);
                if (s[left++]==c) bonus--;
            }
            ans[c-'a'][l] = max;
            pw.println(max);
        }
        pw.close();
        br.close();
    }
}