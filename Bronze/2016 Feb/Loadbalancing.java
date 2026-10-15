import java.util.*;
import java.io.*;
import java.lang.*;

public class Loadbalancing {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        Cor [] Cors = new Cor[N];
        int xsum = 0; int ysum = 0;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            xsum+=x;ysum+=y;
            Cors[i] = new Cor(x, y);
        }
        br.close();
        double xuse = (double)xsum/(double)(2*N);
        double yuse = (double)ysum/(double)(2*N);
        //System.out.println(xuse + " " + yuse);
        int a = (int)Math.round(xuse)*2;
        int b = (int)Math.round(yuse)*2;
        //System.out.println(a + " " + b);
        int q1=0, q2 = 0, q3 = 0, q4 = 0;
        for (int i=0;i<N;i++) {
            if (Cors[i].x>a) {
                if (Cors[i].y>b) {q1++;}
                else if (Cors[i].y<b) {q4++;}
            } else if (Cors[i].x<a) {
                if (Cors[i].y>b) {q2++;}
                else if (Cors[i].y<b) {q3++;}
            }
        }
        pw.println(Math.max(q1, Math.max(q2, Math.max(q3, q4))));
        pw.close();
    }
}
final class Cor {
    int x;
    int y;
    public Cor(int _x, int _y) {
        this.x = _x;
        this.y = _y;
    }
}
