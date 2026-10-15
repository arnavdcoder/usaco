import java.util.*;
import java.io.*;
import java.lang.*;

public class Candycanereal {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long [] Cows = new long [N+1];
        Cows[0] = 0;
        long [] Canes = new long [M];
        st = new StringTokenizer(br.readLine());
        for (int i=1;i<N+1;i++) {
            Cows[i] = Long.parseLong(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<M;i++) {
            Canes[i] = Long.parseLong(st.nextToken());
        }
        long max;
        for (int i=0;i<M;i++) {
            max = 0;
            long [] Cows2 = Cows.clone();
            for (int j=1;j<N+1;j++) {
                max = Math.max(max, Cows[j-1]);
                //System.out.println(j + " " + Cows2[j] + " " + Canes[i] + " " + max);
                if (Cows2[j]<=max) {continue;}
                if (Canes[i]<=max) {break;}
                if (Canes[i]>=Cows2[j]) {
                    Cows2[j]+=Cows2[j]-max;
                } else {
                    Cows2[j]+=Canes[i]-max;
                }
            }
            Cows = Cows2.clone();
        }
        for (long ans : Cows) {
            if (ans==0) {continue;}
            pw.println(ans);
        }
        pw.close();
    }
}