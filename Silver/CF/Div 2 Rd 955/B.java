import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long x = Long.parseLong(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            while (k>0) {
                int sub = (int) (y - (x%y));
                if (sub>k) {x+=k;break;}
                k-=sub;
                x+=sub;
                long divnum = y;
                while (x%(divnum*y)==0) {
                    divnum*=y;
                }
                x/=divnum;
            }
            pw.println(x);
        }
        pw.close();
    }
}
