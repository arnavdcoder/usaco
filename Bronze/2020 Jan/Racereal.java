import java.util.*;
import java.io.*;

public class Racereal {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("race.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("race.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long K = Long.parseLong(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int [] Xs = new int [N];
        for (int i=0;i<N;i++) {
            Xs[i] = Integer.parseInt(br.readLine());
        }
        br.close();
        for (int msped : Xs) {
            for (int i=1;i<65536;i++) {
                long check = solve(i, msped);
                long cmin1 = solve(i-1, msped);
                if (cmin1 < K && check >= K) {
                    pw.println(i);
                    break;
                }
            }
        }
        pw.close();
    }
    public static long solve(int T, int s) {
        long D;
        if (T>s) {
            long MRS = (long) s + (long) Math.floor((double)(T-s)/2);
            if ((T-s)%2==0) {
                D = (MRS*(MRS+1)/2) + ((MRS-(long)s)*(MRS+s-1)/2);
            } else {
                D = (MRS*(MRS+1)/2) + ((1+MRS-(long)s)*(MRS+s)/2);
            }
        } else {
           D = (long) T*(T+1)/2; 
        }
        return D;
    }
}