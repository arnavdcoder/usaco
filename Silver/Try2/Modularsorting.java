import java.util.*;
import java.io.*;

public class Modularsorting {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        ArrayList<Integer> factors = new ArrayList<>();
        ArrayList<TreeSet<Integer>> breakpoints = new ArrayList<>();
        while (T-->0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            for (int i=2;i<=Math.sqrt(M);i++) {
                if (M%i==0) {
                    factors.add(i);
                    factors.add(M/i);
                }
            }
            Collections.sort(factors);
            int[] arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
            for (int factor : factors) {
                breakpoints.add(new TreeSet<>());
                for (int i=1;i<N;i++) {
                    if (arr[i-1]%factor>arr[i]%factor) 
                        breakpoints.get(breakpoints.size()-1).add(i);
                }
            }
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                int t = Integer.parseInt(st.nextToken());
                if (t==1) {
                    int idx = Integer.parseInt(st.nextToken())-1;
                    int v = Integer.parseInt(st.nextToken()); int ind = 0;
                    arr[idx] = v;
                    for (int factor : factors) {
                        breakpoints.get(ind).remove(idx);
                        breakpoints.get(ind).remove(idx+1);
                        if (idx>0 && arr[idx-1]%factor>arr[idx]%factor) {
                            breakpoints.get(ind).add(idx);
                        }
                        if (idx<N-1 && arr[idx]%factor>arr[idx+1]%factor) {
                            breakpoints.get(ind).add(idx+1);
                        }
                        ind++;
                    }
                } else {
                    int keff = gcd(Integer.parseInt(st.nextToken()), M);
                    int ind = Collections.binarySearch(factors, keff);
                    int size = ind<0?0:breakpoints.get(ind).size();
                    if (size < M/keff) pw.println("YES");
                    else pw.println("NO");
                }
            }
            factors.clear();
            breakpoints.clear();
        }
        pw.close();
        br.close();
    }
    public static int gcd(int a, int b) {
        if (b>a) return gcd(b, a);
        if (a==0 || b==0) return a+b;
        return gcd(b, a%b);
    }
}
