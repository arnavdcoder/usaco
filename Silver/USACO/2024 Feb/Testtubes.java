import java.util.*;
import java.io.*;

public class Testtubes {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        Stack<Integer> T1, T2;
        int T3;
        T1 = new Stack<Integer>();
        T2 = new Stack<Integer>();
        int T = Integer.parseInt(br.readLine());
        int N, P;
        int [] TT1, TT2;
        StringTokenizer st;
        String S1, S2;
        for (int u=0;u<T;u++) {
            T1.clear();
            T2.clear();
            T3 = 0;
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            P = Integer.parseInt(st.nextToken());
            TT1 = new int[N];
            TT2 = new int[N];
            st = new StringTokenizer(br.readLine());
            S1 = st.nextToken();
            st = new StringTokenizer(br.readLine());
            S2 = st.nextToken();
            for (int i=0;i<N;i++) {
                TT1[i] = S1.charAt(i) + '0';
                TT2[i] = S2.charAt(i) + '0';
            }
            int ans1 = 0;
            String Ans1 = "";
            T1.push(TT1[0]);
            for (int el : TT1) {if (el!=T1.peek()) {T1.push(el);}}
            T2.push(TT2[0]);
            for (int el : TT2) {if (el!=T2.peek()) {T2.push(el);}}
            
        }    
        pw.close();
    }
}