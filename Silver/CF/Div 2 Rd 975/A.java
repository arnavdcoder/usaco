import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] Arr;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {Arr[i] = Integer.parseInt(st.nextToken());}
            int num1 = 0;
            int max1 = 0;
            int num2 = 0;
            int max2 = 0;
            for (int i=0;i<N;i+=2) {
                num1++;
                max1 = Math.max(max1, Arr[i]);
            }
            for (int i=1;i<N;i+=2) {
                num2++;
                max2 = Math.max(max2, Arr[i]);
            }
            int ans1 = num1+max1;
            int ans2 = num2+max2;
            pw.println(Math.max(ans1, ans2));
        }
        pw.close();
        br.close();
    }
}