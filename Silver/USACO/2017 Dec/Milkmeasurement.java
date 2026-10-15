import java.util.*;
import java.io.*;

public class Milkmeasurement {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br =  new BufferedReader(new FileReader("measurement.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter("measurement.out");
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int G = Integer.parseInt(st.nextToken());
        TreeSet<Integer> board = new TreeSet<>();
        TreeMap<Integer, Integer> vals = new TreeMap<>();
        TreeMap<Integer, Integer> cows = new TreeMap<>();
        ArrayList<E> e = new ArrayList<>();
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            e.add(new E(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }
        br.close();
        for (E x : e) {
            board.add(x.cow);
        }
        Collections.sort(e);
        board.add(-1);
        for (int cow : board) {
            cows.put(cow, G);
        }
        vals.put(G, board.size());
        int ans = 0;
        for (E x : e) {
            int ogmaxKey = vals.lastKey();
            int ogmaxNum = vals.get(vals.lastKey());
            int ogval = cows.get(x.cow);
            vals.put(cows.get(x.cow), vals.get(cows.get(x.cow))-1);
            if (vals.get(cows.get(x.cow))==0) vals.remove(cows.get(x.cow));
            cows.put(x.cow, cows.get(x.cow)+x.change);
            if (vals.containsKey(cows.get(x.cow))) vals.put(cows.get(x.cow), vals.get(cows.get(x.cow))+1);
            else vals.put(cows.get(x.cow), 1);
            int maxKey = vals.lastKey();
            int maxNum = vals.get(vals.lastKey());
            int val = cows.get(x.cow);
            //if (maxKey!=ogmaxKey && maxKey==val && ogmaxKey!=ogval || maxNum!=ogmaxNum) ans++;
            //he gets added or removed
            if (maxNum!=ogmaxNum) ans++;
            //he jumps to the top
            else if (ogmaxKey!=ogval && maxKey==val) ans++;
            //he falls from the top
            else if (ogmaxKey==ogval && maxKey!=val) ans++;
        }
        pw.println(ans);
        pw.close();
    }
}
class E implements Comparable<E> {
    int cow, day, change;
    public E(int d, int id, int c) {
        day = d;
        cow =id;
        change = c;
    }
    public int compareTo(E e) {
        return Integer.compare(day, e.day);
    }
}