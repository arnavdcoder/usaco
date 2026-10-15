import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] Arr = new int [3];
        StringTokenizer st;
        for (int i=0;i<T;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0;j<3;j++) {
                Arr[j] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(Arr);
            pw.println(Arr[2] - Arr[0]);
        }
        pw.close();
        br.close();
    }
}