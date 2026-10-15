import java.util.*;
import java.io.*;

public class Puzzles {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        if (N==1) {
            pw.println(1.0);
            pw.close();
            return;
        }
        StringTokenizer st = new StringTokenizer(br.readLine());
        int [] par = new int[N];
        int [] sizes = new int[N];
        int [] time = new int[N];
        Children [] childs = new Children[N];
        time[0] = 2;
        childs[0] = new Children();
        for (int i=1;i<N;i++) {
            childs[i] = new Children();
            par[i] = Integer.parseInt(st.nextToken())-1;
            childs[par[i]].kids.add(i);
        }
        for (int i=N-1;i>=0;i--) {
            sizes[i]++;
            sizes[par[i]]+=sizes[i];
        }
        for (int i=0;i<N;i++) {
            int sum_child_times = 0;
            for (int child : childs[i].kids) {
                sum_child_times += sizes[child];
            }
            for (int child : childs[i].kids) {
                time[child] = time[i]+2+sum_child_times-sizes[child];
            }
        }
        StringBuilder ans = new StringBuilder();
        ans.append(time[0]/2.0);
        for (int i=1;i<N;i++) {
            ans.append(" "+time[i]/2.0);
        }
        pw.println(ans);
        pw.close();
    }
    static class Children {
        TreeSet<Integer> kids;
        public Children() {
            kids = new TreeSet<>();
        }
        public String toString() {
            return kids.toString();
        }
    }
}