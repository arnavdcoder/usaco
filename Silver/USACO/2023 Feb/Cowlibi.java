import java.util.*;
import java.io.*;

public class Cowlibi {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int G = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        F [] fs = new F[G];
        C [] cows = new C[N];
        for (int i=0;i<G;i++) {
            st=  new StringTokenizer(br.readLine());
            fs[i] = new F(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
        for (int i=0;i<N;i++) {
            st=  new StringTokenizer(br.readLine());
            cows[i] = new C(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
        Arrays.sort(fs);
        Arrays.sort(cows);
        //for (C x : cows) pw.println(x.t);
        int ind = 0;
        int ans = 0;
        for (int i=0;i<N;i++) {
            while (ind<G && fs[ind].t<cows[i].t) ind++;
            if (ind>=G) ind = G-1;
            long td = fs[ind].t-cows[i].t;
            td*=td;
            long distx = fs[ind].x-cows[i].x;
            long disty = fs[ind].y - cows[i].y;
            distx*=distx;
            disty*=disty;
            boolean works =td<distx+disty;
            if (ind>0 && !works) {
                ind--;
                td = fs[ind].t-cows[i].t;
                td*=td;
                distx = fs[ind].x-cows[i].x;
                disty = fs[ind].y - cows[i].y;
                distx*=distx;
                disty*=disty;
                works|=td<distx+disty;
                ind++;
            }
            if (works) ans++;
        }
        pw.println(ans);
        pw.close();
    }
    
}
class F implements Comparable<F>{
    int x, y, t;
    public F(int x, int y, int t) {
        this.x = x;
        this.y = y;
        this.t = t;
    }
    public int compareTo(F f) {
        return Integer.compare(t, f.t);
    }
}
class C implements Comparable<C> {
    int x, y, t;
    public C(int x, int y, int t) {
        this.x = x;
        this.y = y;
        this.t = t;
    }
    public int compareTo(C f) {
        return Integer.compare(t, f.t);
    }
}