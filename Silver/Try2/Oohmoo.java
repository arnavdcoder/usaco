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
        for (int i=0;i<N;i++)
            arr[i] = Long.parseLong(st.nextToken());
        Arrays.sort(arr);
        for (int i=N-1;i>=N-A;i--) {
            arr[i]+=D;
        }
        long lo = 0;
        long hi = arr[N-1];
        long [] used = new long[N];
        while (lo<hi) {
            long mid = (lo+hi)/2;
            long total = 0;
            boolean possible = true;
            for (int i=N-1;i>=0;i--) {
                if (arr[i]-mid>D) {
                    possible = false;
                    break;
                } if (arr[i]-mid<=0) break;
                total+=arr[i]-mid;
            }
            possible&=total<=B*D;
            if (possible)
                hi = mid;
            else
                lo = mid+1;
        }
        //pw.println(lo);
        long total = 0;
        int i;
        for (i=N-1;i>=0;i--) {
            if (arr[i]-lo<0) break;
            used[i]=arr[i]-lo;
            total+=used[i];
        }
        int maxcnt = N-(i+1);
        long rem = B*D - total;
        for (int j=N-1;j>i;j--) {
            long toAdd = Math.min(D-used[j], rem/maxcnt);
            rem-=toAdd;
            used[j]+=toAdd;
            maxcnt--;
        }
        for (int j=i;j>=0;j--) {
            if (rem<=0) break;
            long toAdd = Math.min(D, rem);
            used[j]+=toAdd;
            rem-=toAdd;
        }
        long ans = 0;
        for (int j=0;j<N;j++) {
            ans+=(arr[j]-used[j])*(arr[j]-used[j]);
            ans%=(long)1e9+7;
        }
        pw.println(ans);
        pw.close();
    }
}
