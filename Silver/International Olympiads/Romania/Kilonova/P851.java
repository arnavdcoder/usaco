import java.util.*;
import java.io.*;

public class P851 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        ArrayList<Long> a = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            a.add(Long.parseLong(st.nextToken()));
        }
        Collections.sort(a);
        ArrayList<Long> vals = new ArrayList<>();
        if (v==1) {
            long num = a.get(0);
            boolean twice = true;
            while (vals.size()<K) {
                vals.add(num);
                num*=2;
                if (num>(long)2e9) break;
            }
            if (vals.size()<K) vals.add(a.get(0));
        } else {
            TreeMap<Long, Integer> map = new TreeMap<>();
            for (long x : a) {
                if (!map.containsKey(x)) map.put(x, 0);
                map.put(x, map.get(x)+1);
            }
            int total = N;
            TreeMap<Long, Integer> toAdd = new TreeMap<>();
            for (long x : map.keySet()) {
                if (x!=map.firstKey() && map.lowerKey(x)*2<=x) {
                    toAdd.put(map.lowerKey(x)*2, 1);
                    total++;
                }
            }
            map.putAll(toAdd);
            while (total<K) {
                long lowest = map.firstKey();
                lowest/=2;
                if (lowest==0) break;
                map.put(lowest, 1);
                total++;
            }
            while (total<K) {
                long highest = map.lastKey();
                highest*=2;
                if (highest>(long)2e9) break;
                map.put(highest, 1);
                total++;
            }
            if (total<K && map.get(map.firstKey())==1) {
                map.put(map.firstKey(), 2);
            }
            for (long x : map.keySet()) {
                for (int i=0;i<map.get(x);i++) {
                    vals.add(x);
                }
            }
        }
        String S = "";
        for (int i=1;i<vals.size();i++) {
            S+=vals.get(i)+" ";
        }
        S+=vals.get(0);
        PrintWriter pw = new PrintWriter(System.out);
        pw.println(S);
        pw.close();
    }
}