import java.util.*;
import java.io.*;

public class Pareidolia {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        char[] S = st.nextToken().toCharArray();
        long ans = 0;
        int b = -1;
        int e = -1;
        int len = 0;
        String bessie = "bessie";
        char c = bessie.charAt(len);
        for (int i=0;i<S.length;i++) {
            if (S[i]==c) {
                if (len==0) b = i;
                len++;
                if (len==6) {
                    e = i;
                    ans+=(long)(b+1)*(S.length-e);
                    len=0;
                    b = e = -1;
                }
                c = bessie.charAt(len);
            }
        }
        pw.println(ans);
        pw.close();
    }
}
