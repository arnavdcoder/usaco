import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int i=0;i<T;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long l = Integer.parseInt(st.nextToken());
            long r = Integer.parseInt(st.nextToken());
            if (l==r && l==1) pw.println(1);
            else pw.println(r-l);
        }
        pw.close();
    }
}