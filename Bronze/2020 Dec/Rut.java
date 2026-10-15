import java.util.*;
import java.io.*;

public class Rut {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int intN = Integer.parseInt(br.readLine());
        StringTokenizer st;
        Cow [] Cs = new Cow [intN];
        ArrayList<Cow> N, E;
        N = new ArrayList<Cow>();
        E = new ArrayList<Cow>();
        for (int i=0;i<intN;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            Cs[i] = new Cow(i, Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            if (S.charAt(0)=='E') {E.add(Cs[i]);}
            else {N.add(Cs[i]);}
        }
        br.close();
        Collections.sort(E, new Ysort());
        Collections.sort(N, new Xsort());
        ArrayList<Cow> IllegalNs = new ArrayList<Cow>();
        for (Cow CE : E) {
            for (Cow CN : N) {
                if (IllegalNs.contains(CN)) {continue;}
                if (CE.x<CN.x && CE.y>CN.y) {
                    //System.out.println("East Cow Coordinates: " + CE.x + " " + CE.y);
                    //System.out.println("North Cow Coordinates: " + CN.x + " " + CN.y);
                    int dE = CN.x-CE.x;
                    int dN = CE.y - CN.y;
                    //System.out.println("Distance East: " + dE);
                    //System.out.println("Distance North: " + dN);
                    //System.out.println("Current E Ans: " + CE.ans);
                    //System.out.println("Current N Ans: " + CN.ans);
                    if (dE>dN) {
                        CE.ans = Math.min(CE.ans, dE);break;
                    } else if (dN>dE) {
                        CN.ans = Math.min(CN.ans, dN);IllegalNs.add(CN);
                    }
                    //System.out.println("Updated E Ans: " + CE.ans);
                    //System.out.println("Updated N Ans: " + CN.ans);
                }
            }
        }
        for (Cow C : Cs) {
            if (C.ans==Integer.MAX_VALUE) {pw.println("Infinity");}
            else {pw.println(C.ans);}
        }
        pw.close();
    }
    static class Cow {
        int id;
        int x;
        int y;
        int ans;
        public Cow(int _id, int _x, int _y) {
            this.id = _id;
            this.x = _x;
            this.y = _y;
            this.ans = Integer.MAX_VALUE;
        }
    }
    static class Ysort implements Comparator<Cow> {public int compare(Cow C1, Cow C2) {return Integer.compare(C1.y, C2.y);}}
    static class Xsort implements Comparator<Cow> {public int compare(Cow C1, Cow C2) {return Integer.compare(C1.x, C2.x);}}
}