import java.util.*;
import java.io.*;

public class Lineup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int Q = Integer.parseInt(br.readLine());
        long [][] q = new long[Q][5];
        long maxt = 0;
        boolean one, two = one = false;
        for (int i=0;i<Q;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            q[i] = new long[]{Integer.parseInt(st.nextToken()), 
                Long.parseLong(st.nextToken()), 
                Long.parseLong(st.nextToken()), i, 0};
            maxt = Math.max(maxt, q[i][2]);
            if (q[i][0]==1) one = true;
            else two = true;
        }
        Arrays.sort(q, (a, b)->{
            if (a[0]!=b[0])
                return Long.compare(b[0], a[0]);
            return Long.compare(a[2], b[2]);
        });
        ArrayList<Long> model = new ArrayList<>();
        if (two) {
            model.add(0L);
            long time = 0;
            for (int i=0;i<Q && q[i][0]==2;i++) {
                while (time<q[i][2]) {
                    long floor = ++time/2;
                    long ele = model.get(0);
                    for (int j=1;j<=floor;j++) {
                        model.set(j-1, model.get(j));
                    }
                    model.set((int)floor, ele);
                    model.add(time);
                }
                q[i][4] = model.get((int)q[i][1]);
            }
            //pw.println(model);
            //pw.println(model.indexOf(1L));
        }
        Arrays.sort(q, (a, b)->Long.compare(a[3], b[3]));
        for (int i=0;i<Q;i++) {
            if (q[i][0]==2) continue;
            long latest = 3*q[i][1]-1;
            long prev = 2*q[i][1]-1;
            if (q[i][1]==0) {
                latest = 1;
                prev = 0;
            }
            if (q[i][2]<prev) {
                q[i][4] = q[i][1];
                continue;
            } else if (q[i][2]<=latest) {
                q[i][4] = latest-q[i][2];
                continue;
            }
            while (q[i][2]>latest) {
                latest += (latest+1)/2+1;
            }
            q[i][4] = latest-q[i][2];
        }
        for (long [] arr : q) pw.println(arr[4]);
        pw.close();
        br.close();
    }
}