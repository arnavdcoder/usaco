import java.util.*;
import java.io.*;

public class Houses {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            String S = br.readLine();
            int totalZs = 0;
            int totalOs = 0;
            for (int i=0;i<N;i++) {
                if (S.charAt(i)=='0') {totalZs++;}
                else {totalOs++;}
            }
            int currZs = 0;
            int currOs = 0;
            int ans = 0;
            double min = Double.MAX_VALUE;
            for (int i=0;i<=N;i++) {
                if (i!=0) {
                    if (S.charAt(i-1)=='0') {currZs++;}
                    else {currOs++;}
                    //System.out.println(i + " " + currZs + " " + currOs);
                }
                if (currZs>=Math.ceil((double)i/2) && (totalOs-currOs)>=Math.ceil((double)(N-i)/2)) {
                    //System.out.println("hi");
                    if (Math.abs(((double)N/2)-i)<min) {
                        min = Math.abs(((double)N/2)-i);
                        ans = i;
                    }
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}