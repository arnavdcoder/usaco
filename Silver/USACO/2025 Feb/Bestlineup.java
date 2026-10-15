import java.util.*;
import java.io.*;

public class Bestlineup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        StringTokenizer st;
        TreeSet<Integer> keyInds = new TreeSet<>();
        int [] a;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            keyInds.add(N);
            keyInds.add(-1);
            st = new StringTokenizer(br.readLine());
            a = new int[N];
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
                if (!freq.containsKey(a[i])) freq.put(a[i], 1);
                else freq.put(a[i], freq.get(a[i])+1);
            }
            for (int i=0;i<N;i++) {
                if (a[i]==freq.lastKey()) {
                    keyInds.add(i);
                }
                freq.put(a[i], freq.get(a[i])-1);
                if (freq.get(a[i])==0) {
                    freq.remove(a[i]);
                }
            }
            freq.clear();
            int move = -5;
            int be4 = -5;
            int max = 0;
            for (int i=0;i<N;i++) {
                if (keyInds.contains(i)) {
                    int next = keyInds.higher(i)<N ? a[keyInds.higher(i)] : 0;
                    if (max>=next && max!=0) {
                        move = i;
                        be4 = keyInds.lower(i);
                        for (int j=be4+1;j<i;j++) {
                            if (!freq.containsKey(a[j])) freq.put(a[j], 1);
                            else freq.put(a[j], freq.get(a[j])+1);
                        }
                        for (int j=be4+1;j<i;j++) {
                            if (a[j]==freq.lastKey() && a[j]>=next) {
                                keyInds.add(j);
                            }
                            freq.put(a[j], freq.get(a[j])-1);
                            if (freq.get(a[j])==0) {
                                freq.remove(a[j]);
                            }
                        }
                        break;
                    }
                    max = 0;
                }
                else max = Math.max(a[i], max);
            }
            while (keyInds.size()>2) {
                int val = keyInds.pollFirst();
                if (val!=-1) pw.print(a[val]+" ");
                if (val==be4) {
                    keyInds.remove(move);
                    if (keyInds.size()==1) {
                        pw.println(a[move]);
                    } else {
                        pw.print(a[move]+" ");
                    }
                }
            }
            if (keyInds.size()>1) pw.println(a[keyInds.pollFirst()]);
            freq.clear();
            keyInds.clear();
        }
        pw.close();
        br.close();
    }
}