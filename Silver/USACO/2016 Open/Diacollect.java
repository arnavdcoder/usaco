import java.util.*;
import java.io.*;

public class Diacollect {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("diamond.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("diamond.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [] Arr = new int[N];
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(Arr);
        int l1 = 0, r1=0, l2=0, r2=0, ans=0;
        while (r1<N) {
            if (r1<(N-1) && Arr[r1+1]-Arr[l1]<=K) {r1++;}
            else {
                l1++;
                if (l1>r1) r1=l1;
                if (r1==N) break;
            }
            r2=0;l2=r2;
            if (l1<=l2 && r1>=l2) l2=r1+1;
            if (l1<=r2 && r1>=r2) r2=r1+1;
            while (r2<N) {
                if (r2<(N-1) && Arr[r2+1]-Arr[l2]<=K) {
                    r2++;
                    if (l1<=r2 && r1>=r2 && r2<(N-1) && Arr[r2+1]-Arr[l2]<=K) r2=r1+1;
                    else {break;}
                } else {
                    l2++;
                    if (l1<=l2 && r1>=l2) l2=r1+1;
                    if (l2>r2) r2=l2;
                    if (r2==N) break;
                }
                if (!(l2<l1 && r2>r1)) {
                    ans = Math.max(ans, r1-l1+r2-l2+2);
                    pw.println("Answer: " + (r1-l1+r2-l2+2) + " | " + "l1: " + l1 +" | " + "r1: " + r1 +" | " + "l2: " + l2 +" | " + "r2: " + r2);
                }
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}