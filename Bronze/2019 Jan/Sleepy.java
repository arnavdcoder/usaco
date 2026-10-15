import java.util.*;
import java.io.*;
import java.lang.*;

public class Sleepy {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] Arr = new int [N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(st.nextToken());
        }
        int sorted = 1;
        for (int i=N-1;i>0;i--) {
            if (Arr[i]>Arr[i-1]) {sorted++;}
            else {break;}
        }
        pw.println(N-sorted);
        pw.close();
    }
}