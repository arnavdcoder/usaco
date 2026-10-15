import java.util.*;
import java.io.*;

public class Milkbuckets {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        long[] arr = new long[N]; int crit = 19;
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }
        long T = arr[0]+1; long logT = (long)log(T);
        for (int i=1;i<N;i++) {
            T = T*((arr[i]+arr[i-1]-1)/arr[i-1]);
            logT+=(long)log(((arr[i]+arr[i-1]-1)/arr[i-1]));
            if (logT>=crit) break;
        }
        int Q = Integer.parseInt(br.readLine());
        for (int u=0;u<Q;u++) {
            st = new StringTokenizer(br.readLine());
            int ind = Integer.parseInt(st.nextToken())-1;
            long nuevo = Long.parseLong(st.nextToken());
            long t = Long.parseLong(st.nextToken());
            boolean good = logT<crit;
            if (ind==0) {
                T/=(arr[ind]+1);
                logT-=(long)log(arr[ind]+1);
                T/=((arr[ind+1]+arr[ind]-1)/arr[ind]);
                logT-=(long)log((arr[ind+1]+arr[ind]-1)/arr[ind]);
                arr[ind] = nuevo;
                T*=(arr[ind]+1);
                logT+=log(arr[ind]+1);
                T*=((arr[ind+1]+arr[ind]-1)/arr[ind]);
                logT+=(long)log((arr[ind+1]+arr[ind]-1)/arr[ind]);
                
            } else if (ind==N-1) {
                T/=((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                logT-=(long)log((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                arr[ind] = nuevo;
                T*=((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                logT+=(long)log((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
            } else {
                T/=((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                logT-=(long)log((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                T/=((arr[ind+1]+arr[ind]-1)/arr[ind]);
                logT-=(long)log((arr[ind+1]+arr[ind]-1)/arr[ind]);
                arr[ind] = nuevo;
                T*=((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                logT+=(long)log((arr[ind]+arr[ind-1]-1)/arr[ind-1]);
                T*=((arr[ind+1]+arr[ind]-1)/arr[ind]);
                logT+=(long)log((arr[ind+1]+arr[ind]-1)/arr[ind]);
            }
            if (logT>=crit) {pw.println(0);continue;}
            else if (!good) {
                T = arr[0]+1; logT = (long)log(T);
                for (int i=1;i<N;i++) {
                    T = T*((arr[i]+arr[i-1]-1)/arr[i-1]);
                    logT+=(long)log(((arr[i]+arr[i-1]-1)/arr[i-1]));
                    if (logT>=crit) break;
                }
                if (logT>=crit) {pw.println(0);continue;}
            }
            long f = (long)((t-(N-1))/(T) * arr[N-1]);
            pw.println(f);
        }
        pw.close();
        br.close();
    }
    public static double log(long x) {
        return Math.log(x)/Math.log(10);
    }
}