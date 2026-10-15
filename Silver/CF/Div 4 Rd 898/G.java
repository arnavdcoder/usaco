import java.util.*;
import java.io.*;

public class G {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        ArrayList<Integer> nums = new ArrayList<>();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            if (!S.contains("A") || !S.contains("B")) {
                pw.println(0);
                continue;
            }
            nums.clear();
            if (S.charAt(0)=='B') nums.add(0);
            int ind = 0;
            boolean sum = false;
            int min = Integer.MAX_VALUE;
            int ans = 0;
            int numB = 0;
            int numA = 0;
            while (ind<S.length()) {
                char cc = S.charAt(ind);
                int toAdd = 1;
                ind++;
                while (ind<S.length() && S.charAt(ind)==cc) {ind++;toAdd++;}
                nums.add(toAdd);
                if (nums.size()%2==0) {
                    numB++;
                    if (toAdd>1) sum = true;
                }
                else if (nums.size()%2==1) {
                    numA++;
                    min = Math.min(min, toAdd);
                    ans+=toAdd;
                }
            }
            if (sum) {
                pw.println(ans);
            } else if (numA<=numB) {
                pw.println(ans);
            } else {
                pw.println(ans-min);
            }
        }
        pw.close();
        br.close();
    }
}