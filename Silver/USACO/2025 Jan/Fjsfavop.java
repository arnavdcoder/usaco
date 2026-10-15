import java.io.*;
import java.util.*;

public class Fjsfavop {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int [] a = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) a[i] = Integer.parseInt(st.nextToken());
            ArrayList<Pair> dif = new ArrayList<>();

        }
    }
    public static void findPoints(int i, int M, ArrayList<Pair> dif) {
        //Two Slopes
        if (i==M/2 || (M%2==0 && (M-1)/2==i)) {
            dif.add(new Pair(0, -1));
            dif.add(new Pair(i, 2));
        }
        //Three Slopes - 1 0
        else if (M%2==1 && (M+1)/2==i) {
            dif.add(new Pair(1, -1));
            dif.add(new Pair(i, 2));
        }
        //Three Slopes - 0 0s
        else if (M%2==0) {
            if (i<(M/2))
        }
        //Four Slopes

    }
}
class Pair implements Comparable<Pair> {
    int a, b;
    public Pair(int x, int y) {
        a = x;
        b = y;
    }
    public int compareTo(Pair p) {
        return Integer.compare(b, p.b);
    }
}