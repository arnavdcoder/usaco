import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            TreeMap<Integer, Integer> map = new TreeMap<>();
            boolean pos = false;
            int dup = 0;
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st =new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (map.containsKey(x)) {map.put(x, map.get(x)+1);pos = true;dup = Math.max(x, dup);}
                else map.put(x, 1);
            }
            if (!pos) {pw.println(-1);continue;}
            String ans = dup+" "+dup+" ";
            if (map.get(dup)>3) {
                ans+=dup+" "+dup;
                pw.println(ans);
                continue;
            } if (map.get(dup)>2) {
                if (dup!=map.lastKey() && map.higherKey(dup)<3*dup) {
                    ans+=dup+" "+map.higherKey(dup);
                    pw.println(ans);
                    continue;
                }
                if (dup!=map.firstKey()) {
                    ans+=dup+" "+map.firstKey();
                    pw.println(ans);
                    continue;
                }
            }
            int numcnt = 2;
            for (int x : map.keySet()) {
                if (x==dup) continue;
                if (map.get(x)>1) {
                    ans+=x+" "+x;
                    numcnt = 4;
                    break;
                }
            }
            for (int x : map.keySet()) {
                if (numcnt==4) break;
                if (x==dup) continue;
                if (x!=map.firstKey()) {
                    int lo = map.lowerKey(x);
                    if (lo==dup) {
                        if (dup!=map.firstKey()) {
                            lo = map.lowerKey(lo);
                        } else continue;
                    }
                    if (dup+dup+lo>x) {
                        ans+=lo+" "+x;
                        numcnt = 4;
                        break;
                    }
                }
            }
            if (numcnt==4) pw.println(ans);
            else pw.println(-1);
        }
        pw.close();
        br.close();
    }
}