import java.util.*;
import java.io.*;

public class C1398 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        String S;
        int N;
        long ans, a;
        int [] Arr; 
        long [] Prefix;
        HashMap<Long, Long> map = new HashMap<Long,Long>();
        for (int u=0;u<T;u++) {
            N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            S = st.nextToken();
            Arr = new int [N];
            for (int i=0;i<N;i++) {Arr[i] = S.charAt(i) - '0';Arr[i]--;}
            Prefix = new long [N];
            ans = 0;
            Prefix[0] = Arr[0];
            if (Prefix[0]==0) {ans++;}
            for (int i=1;i<N;i++) {
                Prefix[i] = Prefix[i-1] + Arr[i];
                if (Prefix[i]==0) {ans++;}
            }
            map.clear();
            for (int i=0;i<N;i++) {
                if (map.keySet().contains(Prefix[i])) {
                    a = map.get(Prefix[i]);
                    a++;
                    map.remove(Prefix[i]);
                    map.put(Prefix[i], a);
                } else {map.put(Prefix[i], (long)1);}
            }
            
            for (long key : map.keySet()) {
                key = map.get(key);
                ans+=(key)*(key-1)/2;
            }
            pw.println(ans);
        }
        pw.close();
    }
}