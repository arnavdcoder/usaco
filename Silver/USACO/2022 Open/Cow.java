import java.util.*;
import java.io.*;

public class Cow {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        int N = S.length();
        int [] c = new int[N+1];
        int [] o = new int[N+1];
        int [] w = new int[N+1];
        int start = 1;
        if (S.charAt(0)=='C') c[start]++;
        else if (S.charAt(0)=='O') o[start]++;
        else w[start]++;
        for (int i=start+1;i<N+1;i++) {
            c[i] = c[i-1];
            o[i] = o[i-1];
            w[i] = w[i-1];
            if (S.charAt(i-1)=='C') c[i]++;
            else if (S.charAt(i-1)=='O') o[i]++;
            else w[i]++;
        }
        int Q = Integer.parseInt(br.readLine());
        StringBuilder ans = new StringBuilder();
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int beg = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int cs = c[end]-c[beg-1];
            int os = o[end]-o[beg-1];
            int ws = w[end]-w[beg-1];
            cs%=2;
            os%=2;
            ws%=2;
            if (cs==1 && os==0 && ws==0 || cs==0 && os==1 && ws==1) {
                ans.append("Y");
            } else ans.append("N");
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
