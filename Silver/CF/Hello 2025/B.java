import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        TreeMap<Integer, Integer> freq =new  TreeMap<Integer, Integer>();
        ArrayList<Integer> f = new ArrayList<Integer>();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (freq.containsKey(x)) freq.put(x, freq.get(x)+1);
                else freq.put(x, 1);
            }
            for (int x : freq.keySet()) {
                f.add(freq.get(x));
            }
            Collections.sort(f);
            int ind = 0;
            while (ind<f.size() && K-f.get(ind)>=0) {
                K-=f.get(ind);
                ind++;
            }
            pw.println(Math.max(1, f.size()-ind));
            f.clear();freq.clear();
        }
        pw.close();
        br.close();
    }
}