import java.util.*;
import java.io.*;

public class Lineup2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int Q = Integer.parseInt(br.readLine());
        Query[] q = new Query[Q];
        for (int i=0;i<Q;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            q[i] = new Query(st.nextToken(), st.nextToken(), st.nextToken());
        }
        for (int i=0;i<Q;i++) {
            if (q[i].type==2) continue;
            long t = (q[i].param==0)?0:(3*q[i].param-1);
            if (q[i].time==0) {
                q[i].ans = 0; continue;
            }
            if (q[i].time<=2*q[i].param-1) {
                q[i].ans = q[i].param; continue;
            } else if (q[i].time<=3*q[i].param-1) {
                q[i].ans = t-q[i].time; continue;
            }
            while (q[i].time>t) {
                t = t+(t+1)/2+1;
            }
            q[i].ans = t-q[i].time;
        }
        for (int i=0;i<Q;i++) {
            if (q[i].type==1) continue;
            if (q[i].time<=q[i].param*2-1) {
                q[i].ans = q[i].param;
                continue;
            }
            long t = q[i].time+q[i].param;
            int mod = (int)(t%3);
            while (t>0 && mod!=2) {
                if (mod==1) t = ((t-1)/3)*2;
                else t = (t/3)*2-1;
                mod = (int)(t%3);
            }
            q[i].ans = (t+1)/3;
        }
        for (int i=0;i<Q;i++) {
            pw.println(q[i].ans);
        }
        pw.close();
        br.close();
    }
    static class Query {
        long time, param;
        int type;
        long ans;
        public Query(String ty, String p, String ti) {
            time = Long.parseLong(ti);
            type = Integer.parseInt(ty);
            param = Long.parseLong(p);
        }
    }
}