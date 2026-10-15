import java.util.*;
import java.io.*;

public class Copystring {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            char[] s = (st = new StringTokenizer(br.readLine())).nextToken().toCharArray();
            char[] t = (st = new StringTokenizer(br.readLine())).nextToken().toCharArray();
            //int[] s = new int[N]; int[] t = new int[N];
            /* for (int i=0;i<N;i++) {
                s[i] = ss[i] - 97;
                t[i] = ts[i] - 97;
            } */
            int [] push = new int[N];
            int ops = 0; int left = N-1;
            for (int i=N-1;i>=0;i--) {
                if (left>i) left =i;
                while (left>-1 && s[left]!=t[i]) {
                    left--;
                }
                if (left<0 || s[left]!=t[i]) {
                    ops =-1;
                    break;
                }
                ops = Math.max(i-left, ops);
                push[left] = Math.max(push[left], i-left);
            }
            if (ops==-1 || ops>K) {
                pw.println(-1);
                continue;
            }
            pw.println(ops);
            TreeSet<Integer> pushinds = new TreeSet<>();
            for (int i=0;i<N;i++) {
                if (push[i]>0) pushinds.add(i);
            }
            for (int i=0;i<ops;i++) {
                Integer ele = pushinds.last();
                while (ele!=null) {
                    if (push[ele]>0) {
                        push[ele]--;
                        s[ele+i+1] = s[ele+i];
                    }
                    ele = pushinds.lower(ele);
                }
                pw.println(s);
            }
        }
        pw.close();
    }
}