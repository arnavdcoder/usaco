import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] Arr = new int [50];
        for (int i=0;i<50;i++) {
            Arr[i] = i*2+1;
        }
        for (int u=0;u<T;u++) {
            String S = "";
            int N = Integer.parseInt(br.readLine());
            for (int i=0;i<N;i++) {
                S+=Arr[i]+" ";
            }
            pw.println(S);
        }
        pw.close();
        br.close();
    }
}