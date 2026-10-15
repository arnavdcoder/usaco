import java.util.*;
import java.io.*;

public class Rotate {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("Rotate.in"));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int [] Cows = new int [N];
        for (int i=0;i<N;i++) {
            Cows[i] = i;
        }
        int K = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());
        int [] A = new int [K];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<K;i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        br.close();
        int toRepeat = 0;
        for (int i=0;i<T;i++) {
            int temp = Cows[(A[K-1]+i)%N];
            boolean same=true;
            for (int j=K-1;j>0;j--) {
                int pos=(A[j]+i)%N;
                Cows[pos] = Cows[(A[j-1]+i)%N];
                if (same && (Cows[pos]!=pos)) {same=false;}
            }
            Cows[i%N] = temp;
            if (Cows[i%N]!=i%N) {same=false;}
            if (same && i%N==0) {toRepeat = i;break;} 
        }
        pw.println("Repeat"+ toRepeat);
        if (toRepeat!=0) {
            for (int i=0;i<(T%toRepeat);i++) {
                int temp = Cows[(A[K-1]+i)%N];
                for (int j=K-1;j>0;j--) {
                    Cows[(A[j]+i)%N] = Cows[(A[j-1]+i)%N];
                }
                Cows[i%N] = temp;

            }
        }
        pw.print(Cows[0]);
        for (int i=1;i<N;i++) {
            pw.print(" " + Cows[i]);
        }
        pw.close();
    }
    /* public static boolean check(int [] Arr, int time) {
        boolean toContinue = false;
        if (time==0) {toContinue=true;}
        else if (time%Arr.length==0) {
            for (int i=0;i<Arr.length;i++) {
                if (Arr[i]!=i) {toContinue=true;break;}
            }
        } else {toContinue = true;}
        return toContinue;
    } */
}