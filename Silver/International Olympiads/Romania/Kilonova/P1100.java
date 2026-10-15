import java.util.*;
import java.io.*;

public class P1100 {
    public static void main(String[] args) throws IOException {
        //Convert to c++
        //Change File Input to make it from bug.in
        //Change File Output to make it to bug.out
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int C = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        String num = st.nextToken();
        TreeSet<Character> set = new TreeSet<>();
        int ans = 1;
        boolean first = true;
        boolean hasZero = false;
        for (int i=0;i<num.length();i++) {
            set.add(num.charAt(i));
            if (num.charAt(i)=='0') hasZero=true;
            if (set.size()==10 || (first && set.size()==9 && !set.contains(0))) {
                set.clear();
                ans++;
                first = false;
            }
        }
        if (!hasZero) ans = 1;
        pw.println(ans);
        pw.close();
    }
}