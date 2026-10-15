import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String num = st.nextToken();
            StringBuilder num1s = new StringBuilder();
            StringBuilder num2s = new StringBuilder();
            boolean one = true;
            for (int i=0;i<num.length();i++) {
                if (one) num1s.append(num.charAt(i));
                else num2s.append(num.charAt(i));
                one^=true;
            }
            int num1 = Integer.parseInt(num1s.toString());
            int num2 = 0;
            if (num2s.toString().length()>0)
                num2 = Integer.parseInt(num2s.toString());
            int num100s = 0;
            int num110 = 0;
            int num120s = 0;
            if (num1==0) {
                num120s++;
            } else {
                num110 = 2;
                num100s = Math.max(0, num1-1);
            }
            int num200s = 0;
            int num210 = 0;
            int num220s = 0;
            if (num2==0) {
                num220s++;
            } else {
                num210 = 2;
                num200s = Math.max(0, num2-1);
            }
            long ans = (num200s)*(num100s+num110+num120s)+(num100s)*(num210+num220s)+(num110)*(num210)/2;
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}