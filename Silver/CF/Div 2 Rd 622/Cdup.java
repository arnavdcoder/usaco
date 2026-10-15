import java.util.*;
import java.io.*;

public class Cdup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int [] a = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) a[i] = Integer.parseInt(st.nextToken());
        //System.out.println(Arrays.toString(a));
        Deque<Integer> s = new ArrayDeque<>();
        //l array construction
        int [] less = new int[N];
        for (int i=0;i<N;i++) {
            while (s.size()>0 && a[s.peek()]>=a[i]) s.pop();
            if (s.size()==0) less[i] = -1;
            else less[i] = s.peek();
            s.push(i);
        }
        long [] l = new long[N];
        for (int i=0;i<N;i++) {
            if (less[i]==-1) {
                l[i] = (long)(i+1)*a[i];
            } else {
                l[i] = l[less[i]] + (long)(i-less[i])*a[i];
            }
        }
        s.clear();
        //m array construction
        int [] more = new int[N];
        for (int i=N-1;i>=0;i--) {
            while (s.size()>0 && a[s.peek()]>=a[i]) s.pop();
            if (s.size()==0) more[i] = N;
            else more[i] = s.peek();
            s.push(i);
        }
        long [] r = new long[N];
        for (int i=N-1;i>=0;i--) {
            if (more[i]==N) {
                r[i] = (long)(N-i)*a[i];
            } else {
                r[i] = r[more[i]] + (long)(more[i]-i)*a[i];
            }
        }
        //Find Answer
        //System.out.println(Arrays.toString(l));
        //System.out.println(Arrays.toString(r));
        int bi = 0;
        for (int i=0;i<N;i++) {
            if (l[i]+r[i]-a[i]>l[bi]+r[bi]-a[bi]) bi = i;
        }
        //System.out.println(bi);
        //Construct Answer
        int [] ans = new int[N];
        int ind = bi;
        while (ind>=0) {
            for (int i=less[ind]+1;i<=ind;i++) {
                ans[i] = a[ind];
            }
            if (less[ind]==-1) {
                for (int i=0;i<=ind;i++) {
                    ans[i] = a[ind];
                }
            }
            ind = less[ind];
        }
        //System.out.println(Arrays.toString(ans));
        ind = bi;
        while (ind<N) {
            for (int i=more[ind]-1;i>=ind;i--) {
                ans[i] = a[ind];
            }
            if (more[ind]==-1) {
                for (int i=N-1;i>=ind;i--) {
                    ans[i] = a[ind];
                }
            }
            ind = more[ind];
        }
        //System.out.println(Arrays.toString(ans));
        //System.out.println(Arrays.toString(a));
        br.close();
        ans[bi] = a[bi];
        PrintWriter pw = new PrintWriter(System.out);
        for (int i=0;i<N-1;i++) pw.print(ans[i]+ " "); 
        pw.println(ans[N-1]);
        pw.close();
    }
}