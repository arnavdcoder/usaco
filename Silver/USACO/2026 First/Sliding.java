import java.util.*;
import java.io.*;

public class Sliding {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int [] base = new int[K];
            int [] ind = new int[N];
            int [] flip = new int[N];
            for (int i=0;i<K;i++) {
                ind[i] = i;
                base[i] = 1;
            }
            for (int i=K;i<N;i++) {
                ind[i] = ind[i-K];
            }
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int i=1;i<N-K+1;i++) {
                boolean same = S.charAt(i)==S.charAt(i-1);
                if (same) flip[K+i-1] = flip[i-1];
                else flip[K+i-1] = 1-flip[i-1];
                base[ind[K+i-1]]+=flip[K+i-1]==0?1:-1;
            }
            //pw.println(Arrays.toString(base));
            int [] max = new int[N];
            int [] min = new int[N];
            int maxans = 0;
            int minans = 0;
            int minbase = 0;
            for (int i=0;i<K;i++) {
                if (base[i]>=0) max[i] = 1;
                else max[i] = 0;
                maxans+=max[i];
                min[i] = 1-max[i];
                minans+=min[i];
                if (base[i]*base[i]<base[minbase]*base[minbase])
                    minbase = i;
            }
            if (minans%2!=S.charAt(0)-48) {
                minans-=min[minbase];
                min[minbase] = 1-min[minbase];
                minans+=min[minbase];
            }
            if (maxans%2!=S.charAt(0)-48) {
                maxans-=max[minbase];
                max[minbase] = 1-max[minbase];
                maxans+=max[minbase];
            }
            for (int i=K;i<N;i++) {
                max[i] = (flip[i]==0)?max[ind[i]]:1-max[ind[i]];
                min[i] = (flip[i]==0)?min[ind[i]]:1-min[ind[i]];
                maxans+=max[i];
                minans+=min[i];
            }
            pw.println(minans+" "+maxans);
        }
        pw.close();
        br.close();
    }
}