import java.util.*;
import java.io.*;

public class Lineup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        TreeMap<Integer, TreeSet<Integer>> inds = new TreeMap<>(Comparator.reverseOrder());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            inds.put(N+1, new TreeSet<>());
            inds.get(N+1).add(-1);
            inds.put(-1, new TreeSet<>());
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (!inds.containsKey(x)) inds.put(x, new TreeSet<Integer>());
                inds.get(x).add(i);
            }
            int shiftnum = 0, shiftind = 0, og = 0;
            for (int key : inds.keySet()) {
                if (key==N+1) continue;
                int next = inds.higherKey(key);
                if (next==-1) break;
                if (inds.get(key).last()>inds.get(next).first()) {
                    TreeSet<Integer> modified =  (TreeSet<Integer>) inds.get(key).clone();
                    int last = modified.pollLast();
                    int moveTo = inds.get(inds.lowerKey(key)).last()+1;
                    modified.add(moveTo);
                    if (inds.get(next).ceiling(modified.last())==null) continue;
                    if (inds.get(next).ceiling(last)==null 
                    && inds.get(next).ceiling(modified.last())!=null 
                    || inds.get(next).ceiling(modified.last())<inds.get(next).ceiling(last)) {
                        shiftnum = key;
                        og = last;
                        shiftind = moveTo;
                        break;
                    }
                }
            }
            int [] a = new int[N];
            for (int key : inds.keySet()) {
                if (key==N+1 || key==-1) continue;
                for (int i : inds.get(key)) {
                    a[i] = key;
                }
            }
            inds.clear();
            if (shiftnum!=0) {
                int rem = shiftnum;
                for (int i=shiftind;i<=og;i++) {
                    int ogval = a[i];
                    a[i] = rem;
                    rem = ogval;
                }
            }
            //pw.println(Arrays.toString(a));
            for (int i=0;i<N;i++) {
                int x = a[i];
                if (!inds.containsKey(x)) inds.put(x, new TreeSet<Integer>());
                inds.get(x).add(i);
            }
            inds.put(-1, new TreeSet<>());
            int currentKey = inds.firstKey();
            int ind = inds.firstEntry().getValue().first();
            String ans = "";
            ans+=currentKey;
            while (currentKey!=-1) {
                for (int x : inds.get(currentKey)) {
                    if (x>ind) {
                        ans+=" "+currentKey;
                        ind = x;
                    }
                }
                currentKey = inds.higherKey(currentKey);
            }
            inds.clear();
            pw.println(ans);
        }

        pw.close();
    }
}