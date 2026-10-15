import java.util.*;
import java.io.*;

public class G1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int [] a = new int[N];
        st = new StringTokenizer(br.readLine());
        TreeMap<Integer, Integer> first = new TreeMap<Integer, Integer>();
        TreeMap<Integer, Integer> last = new TreeMap<Integer, Integer>();
        for (int i=0;i<N;i++) {
            a[i] = Integer.parseInt(st.nextToken());
            if (!first.containsKey(a[i])) first.put(a[i], i);
            last.put(a[i], i);
        }
        long [] pref = new long[N];
        while (first.size()>0) {
            int beg = first.pollFirstEntry().getValue();
            int end = last.pollFirstEntry().getValue();
            pref[beg]++;
            pref[end]--;
        }
        TreeSet<Integer> brkpts = new TreeSet<Integer>();
        for (int i=1;i<N;i++) {
            pref[i]+=pref[i-1];
            if (pref[i]==0) brkpts.add(i);
        }
        if (pref[0]==0) brkpts.add(0);
        TreeMap<Integer, Integer> mset = new TreeMap<Integer, Integer>();
        int ans = 0;
        int ind = 0;
        while (brkpts.size()>0) {
            int curr = brkpts.pollFirst();
            int ogInd = ind;
            int max = 0;
            while (ind<=curr) {
                if (!mset.containsKey(a[ind])) mset.put(a[ind], 1);
                else mset.put(a[ind], mset.get(a[ind])+1);
                max = Math.max(max, mset.get(a[ind]));
                ind++;
            }
            ans+=ind-ogInd-max;
            mset.clear();
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}