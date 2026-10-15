import java.util.*;
import java.io.*;

public class Bcount {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("bcount.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("bcount.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());
        int [] Arr = new int [N];
        int [] s1, s2, s3;
        s1 = new int [N+1];
        s2 = new int [N+1];
        s3 = new int [N+1];
        s1[0] = 0;s2[0] = 0;s3[0] = 0;
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(br.readLine());
            s1[i+1]=s1[i];s2[i+1]=s2[i];s3[i+1]=s3[i];
            if (Arr[i]==1) {s1[i+1]++;}
            else if (Arr[i]==2) {s2[i+1]++;}
            else {s3[i+1]++;}
        }
        for (int i=0;i<Q;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int ans1 = s1[b] - s1[a-1];
            int ans2 = s2[b] - s2[a-1];
            int ans3 = s3[b] - s3[a-1];
            pw.println(ans1 + " " + ans2 + " " + ans3);
        }
        pw.close();
        br.close();
    }
}