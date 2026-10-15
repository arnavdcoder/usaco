import java.util.*;
import java.io.*;

public class Mooroute {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("test.in"));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Flight [] F = new Flight[M];
        int [] lay = new int[N];
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            F[i] = new Flight();
            F[i].bl = Integer.parseInt(st.nextToken())-1;
            F[i].bt = Integer.parseInt(st.nextToken());
            F[i].el = Integer.parseInt(st.nextToken())-1;
            F[i].et = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        TreeMap<Integer, Integer> begInds = new TreeMap<Integer, Integer>();
        for (int i=0;i<N;i++) {
            lay[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(F);
        for (int i=0;i<M;i++) {
            int key = F[i].bl;
            if (begInds.containsKey(key)) continue;
            begInds.put(key, i);
        }
        Queue<Integer> q = new LinkedList<Integer>();
        int x = 0;
        while (x<M && F[x].bl==0) {
            q.add(x);
            F[x].v = true;
            x++;
        }
        begInds.put(0, x);
        while (q.size()>0) {
            int curr = q.poll();
            if (begInds.containsKey(F[curr].el)) {
                int i = begInds.get(F[curr].el);
                while (i<M && F[i].bl==F[curr].el && F[i].bt>=F[curr].et+lay[F[curr].el]) {
                    q.add(i);
                    F[i].v = true;
                    i++;
                }
                begInds.put(F[curr].el, i);
            }
        }
        int [] ans = new int[N];
        Arrays.fill(ans, Integer.MAX_VALUE);
        for (Flight f : F) {
            if (f.v) ans[f.el] = Math.min(ans[f.el], f.et);
        }
        ans[0] = 0;
        for (int i=0;i<N;i++) {
            if (ans[i]==Integer.MAX_VALUE) pw.println(-1);
            else pw.println(ans[i]); 
        }
        pw.close();
        br.close();
    }
}
class Flight implements Comparable<Flight> {
    int bl, el, bt, et;
    boolean v;
    public Flight() {
        v = false;
    }
    public int compareTo(Flight x) {
        if (bl!=x.bl) return Integer.compare(bl, x.bl);
        else return Integer.compare(x.bt, bt);
    }
    public String toString() { 
        return "BegLoc: " + bl + " | BegTime: " + bt + " | EndLoc: " + el + " | EndTime: " + et ;
    }
}