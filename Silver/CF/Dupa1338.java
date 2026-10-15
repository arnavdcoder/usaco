import java.util.*;
import java.io.*;

public class Dupa1338 {
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        TreeSet<Long> p2s = new TreeSet<Long>();
        for (int i=0;i<60;i++) {p2s.add(((long)1)<<i);/*System.out.print((((long)1)<<i) + " ");*/}
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            long [] Arr = new long[N];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
            }
            int maxt = 0;
            for (int i=1;i<N;i++) {
                if (Arr[i]<Arr[i-1]) {
                    long dif = Arr[i-1] - Arr[i];
                    maxt = (int) Math.max(maxt, (Math.log(p2s.floor(dif))/Math.log(2))+1);
                    Arr[i] = Arr[i-1];
                }
            }
            pw.println(maxt);
        }
        pw.close();
        br.close();
    }
}

