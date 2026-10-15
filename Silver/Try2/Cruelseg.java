import java.util.*;
import java.io.*;

public class Cruelseg {
    static class Int {
        long a, b;
        int id;
        boolean used;
        public Int(long x, long y, int i) {
            a = x;
            b = y;
            id = i;
            used = false;
        }
        public void use() {
            used = true;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int ogT = T;
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            Int[] arr = new Int[N];
            long [][] l = new long[N][2];
            long [][] r = new long[N][2];
            long ans = 0;
            for (int i=0;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                long x = Long.parseLong(st.nextToken());
                long y = Long.parseLong(st.nextToken());
                arr[i] = new Int(x, y, i);
                l[i] = new long[]{x, i};
                r[i] = new long[]{y, i};
                ans+=(y-x);
            }
            Arrays.sort(l, (a, b)->{
                if (a[0]!=b[0])
                    return Long.compare(a[0], b[0]);
                else return Long.compare(arr[(int)a[1]].b, arr[(int)b[1]].b);
            });
            Arrays.sort(r, (a, b)->{
                if (a[0]!=b[0])
                    return Long.compare(a[0], b[0]);
                else return Long.compare(arr[(int)a[1]].a, arr[(int)b[1]].a);
            });
            int left = 0; int right = N-1; int numpairs = 0;
            while (numpairs<(N+1)/2) {
                if (l[left][1]==r[right][1]) {
                    int prevl = left++;
                    while (left<N && arr[(int)l[left][1]].used) 
                        left++;
                    int prevr = right--;
                    while (right>=0 && arr[(int)r[right][1]].used) 
                        right--;
                    if (left==N || right<0) {
                        numpairs++;
                    } else {
                        numpairs++;
                        long lval = r[right][0]-l[prevl][0];
                        long rval = r[prevr][0]-l[left][0];
                        if (lval>rval) {
                            ans+=lval;
                            arr[(int)l[right][1]].used = true;
                        } else {
                            ans+=rval;
                            arr[(int)l[left][1]].used = true;
                        }
                        arr[(int)l[prevl][1]].used = true;
                    }
                } else {
                    ans+=r[right][0]-l[left][0];
                    arr[(int)r[right][1]].used = true;
                    arr[(int)l[left][1]].used = true;
                    numpairs++;
                }
                while (left<N && arr[(int)l[left][1]].used) 
                    left++;
                while (right>=0 && arr[(int)r[right][1]].used) 
                    right--;
            }
            pw.println(ans);
        }
        pw.close();
    }
}