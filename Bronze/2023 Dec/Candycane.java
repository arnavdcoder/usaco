import java.util.*;
import java.lang.*;
import java.io.*;

public class Candycane {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long [] Heights = new long[N+1];
        long [] Canes = new long [M];
        st = new StringTokenizer(br.readLine());
        Heights[0] = 0;
        for (int i=1;i<N+1;i++) {
            Heights[i] = Long.parseLong(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<M;i++) {
            Canes[i] = Long.parseLong(st.nextToken());
        }
        br.close();
        for (int i=0;i<M;i++) {
            long max = 0;
            long [] Cows2 = Heights.clone();
            for (int j=1;j<N+1;j++) {
                //System.out.println(i + " " + j + " " + " " + Heights[j]);
                max = Math.max(max, Cows2[j-1]);
                //System.out.println(max + " " + Canes[i]);
                if (Heights[j] <= max) {continue;}
                if (Canes[i] <= max) {break;}
                if (Heights[j] <= Canes[i]) {
                    Heights[j]+=Heights[j]-max;
                } else {
                    Heights[j]+=Canes[i]-max;
                }
                //System.out.println(i + " " + j + " " + " " + Heights[j]);
            }
        }
        for (int i=1;i<N+1;i++) {
            pw.println(Heights[i]);
        }
        pw.close();
    }
}