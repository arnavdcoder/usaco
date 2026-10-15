import java.util.*;
import java.io.*;

public class Irreducible {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        int u = Integer.parseInt(br.readLine());
        int [] Prefix = new int[S.length()+1];
        TreeSet<Character> Check = new TreeSet<Character>();
        Prefix[0] = 0;
        Prefix[1] = 1; Check.add(S.charAt(0));
        for (int i=2;i<=S.length();i++) {
            int ogsize = Check.size();
            Prefix[i] = Prefix[i-1] + 1;
            Check.add(S.charAt(i-1));
            if (Check.size()!=ogsize) Prefix[i]++;
        }
        //pw.println(Arrays.toString(Prefix));
        for (int i=0;i<u;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            String use;
            if (b==S.length()) use = S.substring(a-1);
            else use = S.substring(a-1, b);
            int numChars = Prefix[b] - b - Prefix[a-1] + a;
            //pw.println(numChars);
            if (numChars>=3) pw.println("Yes");
            else if (use.length()==1) {pw.println("Yes");}
            else if (use.charAt(0)!=use.charAt(use.length()-1)) {pw.println("Yes");}
            else pw.println("No");
            
        }
        pw.close();
        br.close();
    }
}