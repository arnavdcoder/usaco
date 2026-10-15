import java.util.*;
import java.io.*;

public class Bridge {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int i=0;i<T;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());
            if (B>=(N-1)) {pw.println(1);}
            else {pw.println(N);}
        }
        pw.close();
        br.close();
    }
}