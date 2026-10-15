import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] vals = new int[]{-1, -1, 1, 3, 3};
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            char[] s = st.nextToken().toCharArray();
            TreeSet<Integer> takenIndices = new TreeSet<>();
            int [] counts = new int[5];
            int baseVal = 0;
            for (int i=0;i<N-1;i++) {
                if (s[i]=='?' && (s[i+1]=='X' || s[i+1]=='V')) {
                    counts[0]++;
                    takenIndices.add(i);
                    takenIndices.add(i+1);
                    baseVal+=(s[i+1]=='X')?10:5;
                }
            }
            for (int i=0;i<N-1;i++) {
                if (takenIndices.contains(i) || takenIndices.contains(i+1)) continue;
                if (s[i]=='I' && (s[i+1]=='?')) {
                    counts[4]++;
                    takenIndices.add(i);
                    takenIndices.add(i+1);
                    baseVal-=1;
                }
            }
            for (int i=0;i<N-1;i++) {
                if (takenIndices.contains(i) || takenIndices.contains(i+1)) continue;
                if (s[i]=='?' && (s[i+1]=='?')) {
                    counts[1]++; counts[3]++;
                    takenIndices.add(i);
                    takenIndices.add(i+1);
                }
            }
            for (int i=0;i<N;i++) {
                if (takenIndices.contains(i)) continue;
                if (s[i]=='?') {
                    counts[2]++;
                    takenIndices.add(i);
                }
            }
            for (int i=0;i<N;i++) {
                if (takenIndices.contains(i)) continue;
                if (i<N-1) {
                    if (s[i]=='I' && (s[i+1]=='X' || s[i+1]=='V')) {
                        baseVal-=2;
                    }
                }
                if (s[i]=='I') baseVal+=1;
                else if (s[i]=='V') baseVal+=5;
                else if (s[i]=='X') baseVal+=10;
            }
            int empty = counts[0]+counts[4]+counts[1]+counts[2]+counts[3];
            for (int j=0;j<Q;j++) {
                //int [] foruse = new int[]{counts[0], counts[1], counts[2], counts[3], counts[4]};
                int ans = baseVal;
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int i = Integer.parseInt(st.nextToken());
                int index = 0;
                int filled = 0;
                while (i>0 && index<5) {
                    int rem = Math.min(i, counts[index]);
                    ans+=rem*vals[index];
                    i-=rem;
                    filled+=rem;
                    index++;
                }
                int toUse = Math.min(empty-filled, v);
                ans+=5*toUse;
                filled+=toUse;
                toUse = Math.min(empty-filled, x);
                ans+=10*toUse;
                pw.println(ans);
            }
        }
        pw.close();
        br.close();
    }
}