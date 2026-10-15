import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        Ind [] Arr;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            Ind.K = Integer.parseInt(st.nextToken());
            Arr = new Ind[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) Arr[i] = new Ind(i+1, Integer.parseInt(st.nextToken()));
            Arrays.sort(Arr);
            for (int i=0;i<N-1;i++) {
                Arr[i].compare(Arr[i+1]);
            }
            pw.println(Ind.ind1 + " " + Ind.ind2 + " " + Ind.x);
            Ind.reset();
        }
        pw.close();
        br.close();
    }
}
class Ind implements Comparable<Ind> {
    static int K;
    static int ind1;
    static int ind2;
    static int x;
    static int maxor = Integer.MIN_VALUE;
    int val;
    int num;
    String bin;
    public Ind(int num, int val) {
        this.val = val;
        this.num = num;
        this.tostr();
    }
    public int compareTo(Ind o) {
        return Integer.compare(val, o.val);
    }
    public void tostr() {
        this.bin = "";
        int dummy = this.val;
        for (int i=K-1;i>=0;i--) {
            if (dummy>=Math.pow(2, i)) {
                this.bin+="1";
                dummy-=(int)Math.pow(2, i);
            }
            else this.bin+="0";
        }
    }
    public void compare(Ind o) {
        int dummyX = 0;
        int thisxor = 0;
        for (int i=0;i<K;i++) {
            if (this.bin.charAt(i)==o.bin.charAt(i)) {
                thisxor+=Math.pow(2, K-i-1);
                if (bin.charAt(i)=='0') dummyX+=Math.pow(2, K-i-1);
            }
        }
        if (thisxor>maxor) {
            maxor = thisxor;
            ind1 = num;
            ind2 = o.num;
            x = dummyX;
        }
    }
    public static void reset() {
        maxor = Integer.MIN_VALUE;
        x = 0;
        ind1 = 0;
        ind2 = 0;
        K = 0;
    }
}