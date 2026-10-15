import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        char [] c;
        int [] digs;
        int [] Arr;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            c = st.nextToken().toCharArray();
            if (N==2) {
                pw.println(10*(c[0]-'0')+c[1]-'0');continue;
            }
            digs = new int[N];
            boolean has0 = false;
            for (int i=0;i<N;i++) {
                digs[i] = c[i] - '0';
                if (digs[i]==0) has0 = true;
            }
            if (has0 && N>3) {
                pw.println(0);continue;
            }
            if (has0 && (digs[0]==0 || digs[digs.length-1]==0)) {pw.println(0);continue;}
            int smtdn = Integer.MAX_VALUE;
            int index = 0;
            for (int i=0;i<N-1;i++) {
                int test = digs[i]*10+digs[i+1];
                if (test<smtdn) {
                    if (!(digs[i]==digs[index] && test%10==1)) {
                        smtdn = test;
                        index = i;
                    }
                } else if (digs[i]==digs[index] && smtdn%10==1 && test%10!=1) {
                    smtdn = test;
                    index = i;
                }
            }
            Arr = new int [digs.length-1];
            boolean indexDone = false;
            for (int i=0;i<N;i++) {
                if (i==index) {Arr[i] = digs[i]*10+digs[i+1];i++;indexDone=true;}
                else if (!indexDone) Arr[i] = digs[i];
                else Arr[i-1] = digs[i];
            }
            //pw.println(Arrays.toString(Arr));
            int ans = 0;
            for (int i=0;i<N-1;i++) {
                if (Arr[i]==1) continue;
                else ans+=Arr[i];
            }
            if (ans==0) ans=1;
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}