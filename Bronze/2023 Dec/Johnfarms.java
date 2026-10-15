import java.util.*;
import java.io.*;
import java.lang.*;

public class Johnfarms {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer sth = new StringTokenizer(br.readLine());
            StringTokenizer sta = new StringTokenizer(br.readLine());
            StringTokenizer stt = new StringTokenizer(br.readLine());
            ArrayList<Plant> Plants = new ArrayList<Plant>();
            for (int i=0;i<N;i++) {
                Plants.add(new Plant(Long.parseLong(sth.nextToken()), Long.parseLong(sta.nextToken()), Integer.parseInt(stt.nextToken())));
            }
            br.close();
            Collections.sort(Plants);
            ArrayList<Long> Lows = new ArrayList<Long>();
            ArrayList<Long> Highs = new ArrayList<Long>();
            for (int i=0;i<N-1;i++) {
                //h1 + da1 > h2 + da2
                //d(a1-a2) >h2-h1
                //d > (h2-h1)/(a1-a2)
                long d = 0;
                if (Plants.get(i).h <= Plants.get(i+1).h) {
                    if ((Plants.get(i+1).a - Plants.get(i).a)!=0) {
                        d = (Plants.get(i+1).h - Plants.get(i).h)/(Plants.get(i).a - Plants.get(i+1).a);
                        Highs.add(d);
                    } else {Lows.add(Long.MAX_VALUE);}
                } else if (Plants.get(i).a < Plants.get(i+1).a) {
                    d = (Plants.get(i).h - Plants.get(i+1).h)/(Plants.get(i+1).a - Plants.get(i).a);
                    Lows.add(d);
                }
            }
                long high = Long.MAX_VALUE;
                long low = Long.MIN_VALUE;
                for (long x : Highs) {
                    high = Math.min(high, x);
                }
                for (long x : Lows) {
                    low = Math.max(x, low);
                }
                if (low > high) {pw.println(-1);}
                else {pw.println(low);}
            
        }
        pw.close();
        
    }
}
final class Plant implements Comparable<Plant> {
    long h;
    long a;
    int t;
    public Plant(long _h, long _a, int _t) {
        this.h = _h;
        this.a = _a;
        this.t = _t;
    }
    @Override
    public int compareTo(Plant o) {
        return Integer.compare(t, o.t);
    }
}