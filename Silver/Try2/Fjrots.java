import java.util.*;
import java.io.*;

public class Fjrots {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int [] vals = new int[N]; HashSet<Integer> dvals = new HashSet<>();
        for (int i=0;i<N;i++) {
            vals[i] = Integer.parseInt(st.nextToken());
            dvals.add(vals[i]);
        }
        int numvals = dvals.size();
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        int l = 0; int r = 0;
        int [] leftans = new int[N];
        while (l<N) {
            while (freq.size()<numvals) {
                int rind = r%N;
                if (!freq.containsKey(vals[rind])) freq.put(vals[rind], 1);
                else freq.put(vals[rind], freq.get(vals[rind])+1);
                r++;
            }
            leftans[l] = r-l-1;
            if (freq.get(vals[l])==1) freq.remove(vals[l]);
            else freq.put(vals[l], freq.get(vals[l])-1);
            l++;
        }
        int min = 4*N;
        for (int i=0;i<N;i++) {
            leftans[i] = Math.min(leftans[i], min+i);
            min = Math.min(min, leftans[i]-i);
        }
        freq.clear();
        l = N-1; r = N-1;
        int [] rightans = new int[N];
        while (r>=0) {
            while (freq.size()<numvals) {
                int lind = (l%N+N)%N;
                if (!freq.containsKey(vals[lind])) freq.put(vals[lind], 1);
                else freq.put(vals[lind], freq.get(vals[lind])+1);
                l--;
            }
            rightans[r] = r-l-1;
            if (freq.get(vals[r])==1) freq.remove(vals[r]);
            else freq.put(vals[r], freq.get(vals[r])-1);
            r--;
        }
        min = 4*N;
        for (int i=N-1;i>=0;i--) {
            rightans[i] = Math.min(rightans[i], min-i);
            min = Math.min(min, rightans[i]+i);
        }
        StringBuilder ans = new StringBuilder();
        for (int i=0;i<N;i++) {
            if (i==0) ans.append(Math.min(rightans[i], leftans[i]));
            else ans.append(" "+Math.min(rightans[i], leftans[i]));
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
