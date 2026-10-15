import java.util.*;
import java.io.*;

public class Teleport {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader("teleport.in"));
        pw = new PrintWriter(new FileWriter("teleport.out"));
        int N = Integer.parseInt(br.readLine());
        TreeMap<Integer, Integer> events = new TreeMap<>();
        long total = 0;
        int [][] pairs = new int[N][2];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int xi = Integer.parseInt(st.nextToken());
            int yi = Integer.parseInt(st.nextToken());
            pairs[i][0] = xi;
            pairs[i][1] = yi;
            int d = Math.abs(xi-yi);
            total+=d;
            int xiabs = Math.abs(xi);
            if (d-xiabs<=0) continue;
            int lower = xiabs-d+yi;
            int higher = d-xiabs+yi;
            higher++;
            if (!events.containsKey(lower+1)) events.put(lower+1, -1);
            else events.put(lower+1, events.get(lower+1)-1);

            if (!events.containsKey(yi+1)) events.put(yi+1, 2);
            else events.put(yi+1, events.get(yi+1)+2);

            if (!events.containsKey(higher)) events.put(higher, -1);
            else events.put(higher, events.get(higher)-1);
        }
        br.close();
        long slope = 0;
        long delta = 0;
        long min = Integer.MAX_VALUE;
        long pos = 0;
        while (events.size()>1) {
            slope+=events.firstEntry().getValue();
            delta+=slope*(events.higherKey(events.firstKey())-events.firstKey());
            if (delta<min) pos = events.higherKey(events.firstKey())-1;
            min = Math.min(min, delta);
            events.pollFirstEntry();
        }
        pw.println(total+min);
        //pw.println(pos);
        long tot = 0;
        for (int [] a : pairs) {
            tot+=Math.min(Math.abs(a[0]-a[1]), 
                Math.abs(a[0])+Math.abs(pos-a[1]));
        }
        //pw.println(tot);
        pw.close();
    }
}