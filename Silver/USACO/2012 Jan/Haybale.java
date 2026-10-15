import java.util.*;
import java.io.*;

public class Haybale {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new FileReader("stacking.in"));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("stacking.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [] Hay = new int [N+1];
        Arrays.fill(Hay, 0);
        int [][] Entries = new int [K][2];
        for (int i=0;i<K;i++) {
            st = new StringTokenizer(br.readLine());
            Entries[i][0] = Integer.parseInt(st.nextToken());
            Entries[i][1] = Integer.parseInt(st.nextToken());
        }
        br.close();
        for (int i=0;i<K;i++) {
            Hay[Entries[i][0]]++;
            Hay[Entries[i][1]]--;
        }
        int [] Actual = new int [N+1];
        Actual[0] = 0;
        for (int i=1;i<=N;i++) {
            Actual[i] = Actual[i-1] + Hay[i];
            pw.print(Actual[i] + " ");
        }
        Arrays.sort(Actual);
        pw.println(Actual[(N+1)/2]);
        pw.close();
    }
}