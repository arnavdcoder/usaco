import java.util.*;
import java.io.*;

public class Cowmptency {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());
            TreeSet<Integer> vInds = new TreeSet<>();
            st = new StringTokenizer(br.readLine());
            int [] a = new int[N];
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            int [][] ivs = new int [Q][2];
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                ivs[i][0] = Integer.parseInt(st.nextToken());
                ivs[i][1] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(ivs, Comparator.comparingInt((int[]row) -> row[1]).thenComparingInt((int[]row) -> row[0]));
            boolean exit = false;
            int works = 0;
            for (int i=1;i<Q;i++) {
                if (ivs[i][0]>ivs[i-1][1]) {
                    exit = true;
                    break;
                }
                else works++;
            }
        }
    }
}