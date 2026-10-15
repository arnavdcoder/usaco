import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long N = Integer.parseInt(st.nextToken());
            long A = Integer.parseInt(st.nextToken());
            long B = Integer.parseInt(st.nextToken());
            long C = Integer.parseInt(st.nextToken());
            long init = Math.floorDiv(N, A+B+C);
            long curr = init*(A+B+C);
            init*=3;
            if (curr>=N) {pw.println(init);continue;}
            curr+=A;init++;
            if (curr>=N) {pw.println(init);continue;}
            curr+=B;init++;
            if (curr>=N) {pw.println(init);continue;}
            curr+=C;init++;
            pw.println(init);
        }
        pw.close();
        br.close(); 
    }
}