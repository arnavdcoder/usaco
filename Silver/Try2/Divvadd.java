import java.util.*;
import java.io.*;

public class Divvadd {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            int [] arr = new int[N];
            int [] op = new int[N];
            int [] canc = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
                int numdigs = 0;
                int add = 0;
                int num = arr[i];
                while (num>1) {
                    numdigs++;
                    if (num%2==1) add++;
                    num/=2;
                }
                if (i>0) {
                    op[i]=op[i-1];
                    canc[i] = canc[i-1];
                }
                op[i]+=numdigs+(add>0?1:0);
                if (add==1 && arr[i]%2==1)
                    canc[i]++;
            }
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                int beg = Integer.parseInt(st.nextToken())-1;
                int end = Integer.parseInt(st.nextToken())-1;
                if (beg==0) {
                    pw.println(op[end]-(canc[end]+1)/2);
                } else {
                    pw.println(op[end]-op[beg-1]-(canc[end]-canc[beg-1]+1)/2);
                }
            }
        }
        pw.close();
    }
}