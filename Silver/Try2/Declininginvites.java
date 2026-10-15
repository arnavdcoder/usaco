import java.util.*;
import java.io.*;

public class Declininginvites {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int[] inds = new int[N];
        PriorityQueue<Integer>[] pq = new PriorityQueue[C];
        List<Integer>[] conds = new List[N];
        int [] order = new int[N];
        int [] sizes = new int[C];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<C;i++) sizes[i] = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) order[i] = Integer.parseInt(st.nextToken());
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            conds[i] = new ArrayList<>();
            for (int j=0;j<l;j++) {
                conds[i].add(Integer.parseInt(st.nextToken()));
            }
            Collections.sort(conds[i]);
        }
        for (int i=0;i<C;i++) pq[i] = new PriorityQueue<>(Comparator.reverseOrder());
        ArrayDeque<Long> ans = new ArrayDeque<>();
        long sum = 0;
        for (int i=N-1;i>=0;i--) {
            int cur = order[i];
            boolean complete = false;
            while (!complete) {
                if (inds[cur-1]>=conds[cur-1].size()) break;
                int cond = conds[cur-1].get(inds[cur-1]++)-1;
                pq[cond].add(cur); sum+=cur;
                if (pq[cond].size()>sizes[cond]) {
                    cur = pq[cond].poll(); sum-=cur;
                } else complete = true;
                
            }
            ans.push(sum);
        }
        while (!ans.isEmpty()) 
            pw.println(ans.pop());
        pw.close();
    }
}
