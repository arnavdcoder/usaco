import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        int N, l, r;
        long [] Arr;
        int ans;
        long currsum, futsum, testsum;
        int start;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            l = Integer.parseInt(st.nextToken());
            r = Integer.parseInt(st.nextToken());
            Arr = new long[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
            }
            ans = 0;
            currsum = 0; start = 0;
            for (int i=0;i<N;i++) {
                if (currsum==0) {start = i;}
                futsum = currsum+Arr[i];
                if (futsum>r) {
                    testsum = futsum;
                    while (testsum>r && start<i) {testsum-=Arr[start];start++;}
                    if (testsum>r) {currsum = 0;}
                    else if (testsum>=l && testsum<=r) {currsum=0;ans++;}
                    else {currsum = testsum;}
                } else if (futsum<l) {
                    currsum = futsum;
                } else if (futsum>=l && futsum<=r) {
                    ans++;
                    currsum=0;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}