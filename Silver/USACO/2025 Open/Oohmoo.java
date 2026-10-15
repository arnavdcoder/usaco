import java.util.*;
import java.io.*;

public class Oohmoo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long D = Long.parseLong(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        long [] arr = new long[N];
        for (int i=0;i<N;i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }
        long [] ops = new long[N+1];
        Arrays.sort(arr);
        //FJs operations
        long rem = D*A;
        int r = 0;
        while (r<N) {
            long val = arr[0]+ops[0];
            while (r<N-1 && arr[r+1]==val) {
                r++;
            }
            if (r+1>=N) break;
            ops[0]+=arr[r+1]-val;
            ops[r+1]-=arr[r+1]-val;
        }
    }
}