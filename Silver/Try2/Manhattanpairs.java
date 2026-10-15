import java.util.*;
import java.io.*;

public class Manhattanpairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Pnt [] points = new Pnt[N];
            for (int i=0;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                points[i] = new Pnt(st.nextToken(), st.nextToken(), i);
            }
            Arrays.sort(points, new X());
            for (int i=0;i<N;i++) {
                points[i].xsort = i+1;
            }
            Arrays.sort(points, new Y());
            for (int i=0;i<N;i++) {
                points[i].ysort = i+1;
            }
            ArrayList<Integer> ll = new ArrayList<>();
            ArrayList<Integer> hh = new ArrayList<>();
            ArrayList<Integer> lh = new ArrayList<>();
            ArrayList<Integer> hl = new ArrayList<>();
            for (int i=0;i<N;i++) {
                if (points[i].xsort<=N/2) {
                    if (points[i].ysort<=N/2) {
                        ll.add(i);
                    } else {
                        lh.add(i);
                    }
                } else {
                    if (points[i].ysort<=N/2) {
                        hl.add(i);
                    } else {
                        hh.add(i);
                    }
                }
            }
            for (int i=0;i<ll.size();i++) {
                pw.println(points[ll.get(i)].id +" "+ points[hh.get(i)].id);
            } 
            for (int i=0;i<lh.size();i++) {
                pw.println(points[lh.get(i)].id +" "+ points[hl.get(i)].id);
            }
        }
        pw.close();
    }
    static class Pnt {
        int x, y, id;
        int xsort, ysort;
        public Pnt(String s1, String s2, int i) {
            x = Integer.parseInt(s1);
            y = Integer.parseInt(s2);
            id = ++i;
        }
        public long manhattan(Pnt p) {
            return (long)(Math.abs(x-p.x)+Math.abs(y-p.y));
        }
    }
    static class X implements Comparator<Pnt> {
        public int compare(Pnt a, Pnt b) {
            if (a.x!=b.x)
                return Integer.compare(a.x, b.x);
            else
                return Integer.compare(a.y, b.y);
        }
    }
    static class Y implements Comparator<Pnt> {
        public int compare(Pnt a, Pnt b) {
            if (a.y!=b.y)
                return Integer.compare(a.y, b.y);
            else
                return Integer.compare(a.x, b.x);
        }
    }
}