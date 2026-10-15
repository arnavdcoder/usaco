import java.util.*;
import java.io.*;

public class P5 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            int [] a = new int[N];
            for (int i=0;i<N;i++) a[i] = Integer.parseInt(st.nextToken());
            boolean yes = false;
            for (int hold=0;hold<N;hold++) {
                ArrayDeque<Integer> thing = new ArrayDeque<>();
                boolean addHold = false;
                boolean pos = true;
                for (int j=0;j<N;j++) {
                    if (j==hold) continue;
                    if (thing.size()==0) thing.addFirst(a[j]);
                    else {
                        if (a[j]<=thing.peekFirst()) thing.addFirst(a[j]);
                        else if (a[j]>=thing.peekLast()) thing.addLast(a[j]);
                        else {
                            pos = false;
                            break;
                        }
                    }
                    if (j>hold && !addHold) {
                        if (a[hold]<=thing.peekFirst() || a[hold]>=thing.peekLast()) addHold = true;
                        else break;
                    }
                }
                if (!addHold) {
                    if (a[hold]<=thing.peekFirst() || a[hold]>=thing.peekLast()) addHold = true;
                }
                if (addHold && pos) {
                    yes = true;
                    break;
                }
            }
            pw.println(yes ? "yes" : "no");
        }
        pw.close();
        br.close();
    }
}