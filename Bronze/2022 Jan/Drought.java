import java.util.*;
import java.io.*;

public class Drought {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        boolean cont, oneOut;
        int N;
        long S, sub, min, ans;
        long [] Arr;
        for (int u=0;u<T;u++) {
            cont = false;
            N = Integer.parseInt(br.readLine());
            Arr = new long [N];
            st = new StringTokenizer(br.readLine());
            S = 0;
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
                S+=Arr[i];
            }
            if (N==1) {pw.println(0);}
            else if (N==2) {if (Arr[0]==Arr[1]) {pw.println(0);} else {pw.println(-1);}}
            else {
                if (Arr[0]>Arr[1] || Arr[N-1] > Arr[N-2]) {pw.println(-1);continue;}
                for (int i=N-2;i>0;i-=2) {
                    sub = Arr[i]-Arr[i+1];
                    if (sub<0 || sub>Arr[i-1]) {cont = true;break;}
                    Arr[i]-=sub;Arr[i-1]-=sub;
                }
                if (cont) {pw.println(-1);continue;}
                min = Integer.MAX_VALUE;
                if (N%2==0) {
                    for (int i=0;i<N-1;i+=2) {
                        if (Arr[i]!=Arr[i+1]) {cont=true;break;}
                        min = Math.min(min, Arr[i]);
                    }
                } else {
                    oneOut = false;
                    for (int i=0;i<N-1;i+=2) {
                        min = Math.min(min, Arr[i]);
                        if (Arr[i]!=Arr[i+1]) {
                            if (!oneOut) {oneOut=true;i--;}
                            else {cont = true;break;}
                        }
                    } 
                }
                if (cont) {pw.println(-1);continue;}
                ans = S-(min*N);
                if (ans%2==1) {pw.println(-1);}
                else {pw.println(ans);}
            }
        }
        pw.close();
        br.close();
    }
}