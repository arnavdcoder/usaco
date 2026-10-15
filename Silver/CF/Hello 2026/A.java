import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = start;
            for (int i=1;i<N;i++)
                end = Integer.parseInt(st.nextToken());
            if (start==1 || end==1) {
                pw.println("Alice");
            } else pw.println("Bob");
        }
        pw.close();
    }
}