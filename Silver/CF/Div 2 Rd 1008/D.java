import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st;
            Gate [] left, right;
            long [] leftval, rightval;
            left = new Gate[N];
            right = new Gate[N];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                left[i] = new Gate(st.nextToken(), Integer.parseInt(st.nextToken()));
                right[i] = new Gate(st.nextToken(), Integer.parseInt(st.nextToken()));
            }
            long lppl = 1;
            long rppl = 1;
            long waiting = 0;
            for (int i=0;i<N;i++) {
                waiting += left[i].eval(lppl) + right[i].eval(rppl) - rppl - lppl;
                if (i==N-1) lppl+=waiting;
                else {
                    if (left[i+1].mult && !right[i+1].mult) {
                        lppl+=waiting;
                        waiting = 0;
                    } else if (!left[i+1].mult && right[i+1].mult) {
                        rppl+=waiting;
                        waiting = 0;
                    } else if (left[i+1].mult && right[i+1].mult) {
                        if (left[i+1].num>right[i+1].num) {
                            lppl+=waiting;
                            waiting = 0;
                        } else if (left[i+1].num<right[i+1].num) {
                            rppl+=waiting;
                            waiting = 0;
                        } else {
                            waiting*=left[i+1].num;
                        }
                    }
                }
            }
            pw.println(lppl+rppl);
        }
        pw.close();
        br.close();
    }
}

class Gate {
    boolean mult;
    long num;
    public Gate(String s, int x) {
        num = x;
        mult = s.equals("x") ? true : false;
    }
    public long eval(long x) {
        if (mult) return x*num;
        else return x+num;
    }
}
