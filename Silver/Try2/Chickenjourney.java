import java.util.*;
import java.io.*;

public class Chickenjourney {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            long [] arr = new long[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++)
                arr[i] = Long.parseLong(st.nextToken());
            long shots = 0;
            for (int i=0;i<N;) {
                shots+=arr[i];
                arr[i++]=0;
                while (i<N && arr[i]<i) 
                    arr[i++] = 0;
                if (i<N)
                    arr[i]-=(N-i-1);
            }
            pw.println(shots);
        }
        pw.close();
    }
}
