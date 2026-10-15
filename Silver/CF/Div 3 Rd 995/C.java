import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        TreeSet<Integer> know = new TreeSet<Integer>();
        StringTokenizer st;
        int [] ask;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            ask = new int[M];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<M;i++) {
                ask[i] = Integer.parseInt(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<K;i++) {
                know.add(Integer.parseInt(st.nextToken()));
            }
            String S = "";
            if (know.size()<N-1) {
                for (int i=0;i<M;i++) S+="0";
            } else if (know.size()==N) {
                for (int i=0;i<M;i++) S+="1";
            } else {
                for (int i=0;i<M;i++) {
                    if (know.contains(ask[i])) S+="0";
                    else S+="1";
                }
            }
            pw.println(S);
            know.clear();
        }
        pw.close();
        br.close();
    }
}