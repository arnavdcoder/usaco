import java.util.*;
import java.io.*;

public class Bovine {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        TreeMap<Long, Long> cows = new TreeMap<>();
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            cows.put(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken()));
        }
        TreeMap<Long, Tower> towers = new TreeMap<>();
        while (M>0) {
            long key = cows.lastKey();
            long value = cows.lastEntry().getValue();
            if (value>M) {
                towers.put(key, new Tower(M, M));
                cows.put(key, value-M);
                M = 0;
            } else {
                towers.put(key, new Tower(value, value));
                cows.pollLastEntry();
                M-=value;
            }
        }
        while (cows.size()>0) {
            long weight = cows.lastKey();
            long number = cows.pollLastEntry().getValue();
            while (number>0 && towers.lastKey()>=weight+K) {
                long topweight = towers.lastKey();
                Tower t = towers.pollLastEntry().getValue();
                if (number>=t.numtowers) {
                    if (towers.containsKey(weight)) {
                        Tower temp = towers.get(weight);
                        towers.put(weight, new Tower(t.numcows+t.numtowers+temp.numcows, t.numtowers+temp.numtowers));
                    }
                    else 
                        towers.put(weight, new Tower(t.numcows+t.numtowers, t.numtowers));
                    number-=t.numtowers;
                } else if (number<t.numtowers) {
                    if (towers.containsKey(weight)) {
                        Tower temp = towers.get(weight);
                        towers.put(weight, new Tower(t.numcows+number+temp.numcows, number+temp.numtowers));
                    }
                    else 
                        towers.put(weight, new Tower(t.numcows+number, number));
                    towers.put(topweight, new Tower(0, t.numtowers-number));
                    number = 0;
                }
            }
        }
        long total = 0;
        for (long key : towers.keySet()) {
            total+=towers.get(key).numcows;
        }
        pw.println(total);
        pw.close();
        br.close();
    }
}
class Tower {
    long numcows, numtowers;
    public Tower(long nc, long nt) {
        numcows = nc;
        numtowers = nt;
    }
}