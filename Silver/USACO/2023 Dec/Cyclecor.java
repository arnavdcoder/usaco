import java.util.*;
import java.io.*;

public class Cyclecor {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        TreeSet<Integer> all = new TreeSet<>();
        TreeSet<Integer> one = new TreeSet<>();
        TreeSet<Integer> both = new TreeSet<>();
        for (int i=0;i<N;i++) all.add(i);
        int [] a = new int[K];
        st= new StringTokenizer(br.readLine());
        TreeMap<Integer, Integer> indexes = new TreeMap<>();
        for (int i=0;i<K;i++) {
            a[i] = Integer.parseInt(st.nextToken())-1;
            all.remove(a[i]);
            one.add(a[i]);
            indexes.put(a[i], i);
        }
        int [] b = new int[K];
        int [] c = new int[K];
        st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<K;i++) {
            b[i] = Integer.parseInt(st.nextToken())-1;
            if (one.contains(b[i])) both.add(b[i]);
            all.remove(b[i]);
            c[K-1-i] = b[i];
        }
        int ans = all.size();
        all.clear();
        one.clear();
        int maxFreq = 0;
        TreeMap<Integer, Integer> freqb = new TreeMap<>();
        TreeMap<Integer, Integer> freqc = new TreeMap<>();
        for (int i=0;i<K;i++) {
            if (both.contains(b[i])) {
                int shift = i-indexes.get(b[i])+K;
                shift%=K;
                if (!freqb.containsKey(shift)) freqb.put(shift, 1);
                else freqb.put(shift, freqb.get(shift)+1);
                maxFreq = Math.max(maxFreq, freqb.get(shift));
            }
            if (both.contains(c[i])) {
                int shift = i-indexes.get(c[i])+K;
                shift%=K;
                if (!freqc.containsKey(shift)) freqc.put(shift, 1);
                else freqc.put(shift, freqc.get(shift)+1);
                maxFreq = Math.max(maxFreq, freqc.get(shift));
            }
        }
        pw.println(ans+maxFreq);
        pw.close();
    }
}