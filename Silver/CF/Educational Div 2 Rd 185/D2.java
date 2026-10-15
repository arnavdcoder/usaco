import java.util.*;
import java.io.*;

public class D2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            char [] c = st.nextToken().toCharArray();
            TreeSet<Integer> qs = new TreeSet<>();
            long baseVal = 0;
            for (int i=0;i<N;i++) {
                if (c[i]=='X') {
                    c[i] = 'V';
                    baseVal+=5;
                } else if (c[i]=='?') {
                    c[i] = 'I';
                    qs.add(i);
                }
            }
            for (int i=0;i<N;i++) {
                if (c[i]=='I') {
                    if (i<N-1 && c[i+1]=='V') {
                        baseVal-=1;
                    } else {
                        baseVal+=1;
                    }
                } else baseVal+=5;
            }
            int inc = 0;
            int lasti = -1;
            TreeSet<Integer> usedqs = new TreeSet<>();
            for (int i : qs) {
                if (i<=lasti+1) continue;
                if (c[i-1]=='I') {
                    inc++;
                    lasti = i;
                    usedqs.add(i);
                    //c[i-1] = 'V';
                }
            }
            int same = 0;
            for (int i : qs) {
                if (usedqs.contains(i)) continue;
                boolean cond1 = i==0 || c[i-1]=='V';
                boolean cond2 = i==N-1 || c[i+1]=='I' && !qs.contains(i+1);
                if (cond1 && cond2) {
                    same++;
                    usedqs.add(i);
                }
            }
            int dec = qs.size()-same-inc;
            pw.println(inc+" "+same+" "+dec);
            for (int j=0;j<Q;j++) {
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int i = Integer.parseInt(st.nextToken());
                long ans = baseVal + 5*x;
                //v+=x;
                if (qs.size()-i<=inc) {
                    ans+=(qs.size()-i)*2;
                    
                } else if (qs.size()-i<=inc+same) {

                } else {

                }
            }
        }
        pw.close();
    }
}