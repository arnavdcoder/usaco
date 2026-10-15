import java.util.*;
import java.io.*;

public class Maxmedian {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        st = new StringTokenizer(br.readLine());
        br.close();
        long [] arr = new long[N];
        for (int i=0;i<N;i++)
            arr[i] = Long.parseLong(st.nextToken());
        Arrays.sort(arr);
        long med = arr[N/2];
        long ops = 0;
        for (int i=N/2+1;i<N;i++) {
            if (ops+(arr[i]-med)*(i-N/2)>k) {
                long toAdd=(k-ops)/(i-N/2);
                ops+=toAdd*(i-N/2);
                med+=toAdd;
            } else {
                ops+=(arr[i]-med)*(i-N/2);
                med = arr[i];
            }
        }
        if (ops<k) {
            med+=(k-ops)/(N/2+1);
        }
        pw.println(med);
        pw.close();
    }
}