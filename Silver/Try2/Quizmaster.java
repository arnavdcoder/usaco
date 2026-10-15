import java.util.*;
import java.io.*;

public class Quizmaster {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int [] arr = new int[N];
            int [] keeptrack = new int[M];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(arr);
            int have = 0;
            int r = 0;
            int ans = -1;
            for (int l=0;l<N;) {
                while (r<N && have<M) {
                    TreeSet<Integer> factors = factors(arr[r++], M);
                    for (int factor : factors) {
                        //if (factor>M) break;
                        keeptrack[factor-1]++;
                        if (keeptrack[factor-1]==1)
                            have++;
                    }
                }
                if (have==M) {
                    if (ans!=-1)
                        ans = Math.min(ans, arr[r-1]-arr[l]);
                    else
                        ans = arr[r-1]-arr[l];
                }
                else break;
                TreeSet<Integer> factors = factors(arr[l++], M);
                for (int factor : factors) {
                    //if (factor>M) break;
                    keeptrack[factor-1]--;
                    if (keeptrack[factor-1]==0)
                        have--;
                }
            }
            pw.println(ans);
        }
        pw.close();
    }
    public static TreeSet<Integer> factors(int x, int M) {
        double sqrt = Math.sqrt(x);
        TreeSet<Integer> ans = new TreeSet<>();
        for (int i=1;i<=sqrt;i++) {
            if (i>M) break;
            if (x%i==0) {
                ans.add(i);
                if (x/i<=M) ans.add(x/i);
            }
        }
        return ans;
    }
}