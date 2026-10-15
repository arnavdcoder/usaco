import java.util.*;
import java.io.*;

public class Helpcross {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("helpcross.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("helpcross.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int C = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        ArrayList<Long> Chickens = new ArrayList<Long>();
        ArrayList<Cow> Cows = new ArrayList<Cow>();
        for (int i=0;i<C;i++) {Chickens.add(Long.parseLong(br.readLine()));}
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            Cows.add(new Cow(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken())));
        }
        br.close();
        Collections.sort(Chickens);
        Collections.sort(Cows);
        for (int i=0;i<C;i++) {
            for (int j=0;j<N;j++) {
                if (Cows.get(j).visited) {continue;}
                if (Cows.get(j).start <= Chickens.get(i) && Cows.get(j).end >= Chickens.get(i)) {
                    Cows.get(j).visited = true;break;
                }
            }
        }
        int ans = 0;
        for (int i=0;i<N;i++) {
            if (Cows.get(i).visited) {ans++;}
        }
        pw.println(ans);
        pw.close();
    }
}
final class Cow implements Comparable<Cow> {
    long start;
    long end;
    boolean visited;
    public Cow(long a, long b) {
        this.start = a;
        this.end = b;
        this.visited = false;
    }
    public int compareTo(Cow y) {return Long.compare(end, y.end);}
}