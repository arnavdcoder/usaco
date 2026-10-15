import java.util.*;
import java.io.*;

public class Winning {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        String S = br.readLine();
        TreeMap<Integer, Integer> Answers = new TreeMap<Integer, Integer>();
        for (int i = 1;i<=N;i++) {Answers.put(i, 0);}
        for (int k=1;k<=N;k++) {
            String [] Sarr = new String[N-k+1];
            for (int i = 0;i<(N-k+1);i++) {
                if (i==(N-k)) Sarr[i] = S.substring(i);
                else Sarr[i] = S.substring(i, i+k);
            } 
            for (int l=1;l<=k;l++) {
                TreeSet<String> P = new TreeSet<String>();
                for (String x : Sarr) {
                    TreeSet<String> P1 = new TreeSet<String>();
                }
            }
        }
    }
}
