import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] degOfrem;
        StringTokenizer st;
        String ans = "";
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            long ind = Long.parseLong(br.readLine());
            long sum = 0;
            long num = 0;
            while (sum<ind) {
                sum+=S.length()-num;
                num++;
            }
            long rem = sum - ind;
            rem = S.length()-num+1 - rem;
            //System.out.println(num);
            //num = S.length()-num+1;
            int cnt = 0;
            degOfrem = new int[S.length()];
            int cur = 1;
            for (int i=0;i<S.length()-1;i++) {
                if (S.charAt(i)>S.charAt(i+1)) {
                    degOfrem[i] = cur++;
                }
            }
            for (int i=S.length()-1;i>=0;i--) {
                if (degOfrem[i]==0) degOfrem[i] = cur++;
            }
            //System.out.println(rem);
            int i=0;
            while (cnt<rem && i<S.length()) {
                if (degOfrem[i]>=num) cnt++;
                i++;
            }
            i--;
            ans+=S.charAt(i);
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}