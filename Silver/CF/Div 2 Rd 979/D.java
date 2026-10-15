import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        boolean [] B;
        //ArrayList<Boolean> Curr;
        int [] Arr;
        TreeSet<Integer> set;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) Arr[i] = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            B = new boolean[N];
            B[0] = true; B[N-1] = true;
            set = new TreeSet<Integer>();
            set.add(Arr[0]);
            //Curr = new ArrayList<Boolean>();
            int False = 0;
            for (int i=1;i<N-1;i++) {
                set.add(Arr[i]);
                if (set.last()==i+1) B[i] = true;
                else B[i] = false;
                if (S.substring(i,i+2).equals("LR")) {
                    //Curr.add(B[i]);
                    if (!B[i]) False++;
                }
            }
            for (int i=0;i<Q;i++) {
                int x = Integer.parseInt(br.readLine());x--;
                String S1;
                if (S.charAt(x)=='R') S1 = S.substring(0, x)+'L'+S.substring(x+1);
                else S1 = S.substring(0, x)+'R'+S.substring(x+1);
                if (S.substring(x,x+2).equals("LR")) {
                    //Curr.remove(B[x]);
                    if (!B[x]) False--;
                }
                else if (S.substring(x-1,x+1).equals("LR")) {
                    //Curr.remove(B[x-1]);
                    if (!B[x-1]) False--;
                }
                if (S1.charAt(x-1)=='L' && S1.charAt(x)=='R') {
                    //Curr.add(B[x-1]);
                    if (!B[x-1]) False++;
                }
                else if (S1.charAt(x)=='L' && S1.charAt(x+1)=='R') {
                    //Curr.add(B[x+1]);
                    if (!B[x]) False++;
                }
                S = S1;
                if (False>0) pw.println("no");
                else pw.println("yes");
            }
            //pw.println(B[1]);
        }
        pw.close();
        br.close();
    }
}