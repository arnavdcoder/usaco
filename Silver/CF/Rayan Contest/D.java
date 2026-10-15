import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine());
        TreeSet<Integer> T = new TreeSet<Integer>();
        TreeSet<Integer> O = new TreeSet<Integer>();
        TreeSet<Integer> Z = new TreeSet<Integer>();
        int [] Arr;
        StringTokenizer st;
        for (int u=0;u<t;u++) {
            T.clear();
            O.clear();
            Z.clear();
            int N = Integer.parseInt(br.readLine());
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
                if (Arr[i]==0) Z.add(i);
                else if (Arr[i]==1) O.add(i);
                else T.add(i);
            }
            ArrayList<Ans> toPrint = new ArrayList<Ans>();
            int i = N-1;
            while (T.size()>0 && i>=0 && i>T.first()) {
                if (Arr[i]==0) {
                    int num = O.pollFirst();
                    Z.add(num);
                    Arr[num]--;
                    Arr[i]++;
                    toPrint.add(new Ans(i+1, num+1));
                } if (Arr[i]==1) {
                    int num = T.pollFirst();
                    O.add(num);
                    Arr[num]--;
                    Arr[i]++;
                    toPrint.add(new Ans(i+1, num+1));
                }
                T.add(i);
                i--;
            }
            while (O.size()>0 && i>=0 && i>O.first()) {
                if (Arr[i]==0) {
                    int num = O.pollFirst();
                    Z.add(num);
                    Arr[num]--;
                    Arr[i]++;
                    toPrint.add(new Ans(i+1, num+1));

                }
                O.add(i);
                i--;
            }
            pw.println(toPrint.size());
            for (Ans A : toPrint) pw.println(A.toString());
        }
        pw.close();
        br.close();
    }
}
class Ans {
    int u;
    int v;
    public Ans(int a, int b) {
        u = a;
        v = b;
    }
    public String toString() {
        return u + " " + v;
    }
}