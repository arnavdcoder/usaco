import java.util.*;
import java.io.*;

public class Special {
    public static void main(String[] args) throws IOException {
        char [] Arr = {
            'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
        };
        BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            String S = "";
            if (N%2==0) {
                pw.println("YES");
                for (int i=0;i<N;i++) {
                    S+=Arr[Math.floorDiv(i, 2)];
                }
                pw.println(S);
            } else {
                pw.println("NO");
            }
        }
        pw.close();
        br.close();
    }
}