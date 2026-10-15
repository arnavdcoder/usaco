import java.util.*;
import java.io.*;

public class P1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            int start = 0;
            int end = S.length()-1;
            while (start<S.length()-1 && S.charAt(start)==S.charAt(start+1)) start++;
            while (end>start && S.charAt(end)==S.charAt(end-1)) end--;
            pw.println(S.substring(start, end+1));
        }
        pw.close();
        br.close();
    }
}