import java.util.*;
import java.io.*;

public class Vocabquiz {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int[] par = new int[N+1]; par[0] = -1;
        HashSet<Integer>[] child = new HashSet[N+1];
        for (int i=0;i<N+1;i++) child[i] = new HashSet<>();
        //ArrayList<Integer> leaf = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            par[i+1] = Integer.parseInt(st.nextToken());
            child[par[i+1]].add(i+1);
        }
        //br.close();
        int M = 0;
        for (int i=0;i<N+1;i++) {
            if (child[i].size()==0) M++;
        }
        ArrayDeque<Integer> q = new ArrayDeque<>();
        int [] depths = new int[N+1];
        q.add(0);
        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int c : child[cur]) {
                depths[c] = depths[cur]+1;
                q.add(c);
            }
        }
        for (int i=0;i<M;i++) {
            int word = Integer.parseInt(br.readLine());
            int prev = -1;
            while (word!=-1 && child[word].size()<=1) {
                prev = word;
                word = par[word];
            }
            if (prev!=-1 && word!=-1) {
                pw.println(depths[prev]);
                child[word].remove(prev);
            } else {
                pw.println(depths[prev]);
            }
        }
        pw.close();
        br.close();
    }
}
