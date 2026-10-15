import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int N, M;
        String S;
        char [] SArr;
        int [] Ind;
        String C;
        char [] CArr;
        int lo, hi;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            S = st.nextToken();
            SArr = S.toCharArray();
            st = new StringTokenizer(br.readLine());
            Ind = new int[M];
            for (int i=0;i<M;i++) {
                Ind[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(Ind);
            st = new StringTokenizer(br.readLine());
            C = st.nextToken();
            CArr = C.toCharArray();
            Arrays.sort(CArr);
            //pw.println(Arrays.toString(Ind));
            lo = 0; hi = M-1;
            for (int i=0;i<M;i++) {
                if (i!=M-1 && Ind[i]==Ind[i+1]) {
                    SArr[Ind[i]-1] = CArr[hi];
                    hi--;
                } else {
                    SArr[Ind[i]-1] = CArr[lo];
                    lo++;
                }
            }
            pw.println(String.valueOf(SArr));
        }
        pw.close();
        br.close();
    }
}