import java.util.*;
import java.io.*;

public class Fenwick {
    public static void main(String[] args) throws IOException {
        String problem = "haircut.";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader(problem+"in"));
        pw = new PrintWriter(new FileWriter(problem+"out"));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int [] arr = new int[N];
        for (int i=0;i<arr.length;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            //arr[i] = Math.min(arr[i], N-1);
        }
        Tree fenwick = new Tree(N+1);
        long [] decsperj = new long[N+1];
        long tot = 0;
        for (int i=0;i<arr.length;i++) {
            decsperj[arr[i]]+=fenwick.sum(fenwick.T.length-1)-fenwick.sum(arr[i]+1);
            fenwick.add(arr[i]+1, 1);
        }
        for (long x : decsperj) tot+=x;
        long [] ans = new long[N+1];
        ans[N] = tot - decsperj[N];
        for (int i=N-1;i>-1;i--) {
            ans[i] = ans[i+1] - decsperj[i];
        }
        for (int i=0;i<N;i++)
            pw.println(ans[i]);
        pw.close();
    }
    static class Tree {
        int [] T;
        public Tree(int L) {
            T = new int[L+1];
        }
        public Tree(int [] arr) {
            T = Arrays.copyOf(arr, arr.length);
            for (int i=1;i<T.length;i++) {
                int p = i+(i&-i);
                if (p<T.length) {
                    T[p] += T[i];
                }
            }
        }
        public int sum(int i) {
            int sum = 0;
            while (i>0) {
                sum+=T[i];
                i-=i&-i;
            }
            return sum;
        }
        public void add(int i, int k) {
            while (i<T.length) {
                T[i]+=k;
                i+=i&-i;
            }
        }
    }
}