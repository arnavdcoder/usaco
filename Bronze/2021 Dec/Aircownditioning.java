import java.util.*;
import java.io.*;
import java.lang.*;

public class Aircownditioning {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] Reqs = new int [N];
        int [] Curr = new int[N];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<N;i++) {
            Reqs[i] = Integer.parseInt(st1.nextToken());
            Curr[i] = Integer.parseInt(st2.nextToken());
        }
        int ans = 0;
        for (int i=0;i<N;i++) {
            while (Curr[i]!=Reqs[i]) {
                if (Curr[i]<Reqs[i]) {
                    ans++;
                    int j = i;
                    while (j<N && Curr[j]<Reqs[j]) {
                        Curr[j]++;
                        j++;
                    }
                    j--;
                    //System.out.println(i + " " + j);
                } else {
                    //System.out.println(i);
                    ans++;
                    int j = i;
                    while (j<N && Curr[j]>Reqs[j]) {
                        Curr[j]--;
                        j++;
                    }
                    j--;
                    //System.out.println(i + " " + j);
                }
            }
        }
        pw.println(ans);
        pw.close();
    }
}