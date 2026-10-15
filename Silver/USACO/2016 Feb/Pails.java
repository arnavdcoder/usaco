import java.util.*;
import java.io.*;

public class Pails {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("pails.in"));
        PrintWriter pw =new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("pails.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        br.close();
        int s = Math.min(x, y);
        int b = Math.max(x, y);
        int n = 1;
        HashSet<Ans> ans = new HashSet<Ans>();
        while ((n*s)<=b) {
            ans.add(new Ans(n*s, 1+(2*(n-1))));
            ans.add(new Ans(b-(n*s), 1+(2*n)));
            if (b-(n*s)<s) ans.add(new Ans(b-(n*s)+b, 1+(2*n)+2));
            n++;
        }
        ans.add(new Ans(0, 0));
        ans.add(new Ans(b, 1));
        ans.add(new Ans(s+b, 2));
        int min = Integer.MAX_VALUE;
        for (Ans a : ans) {
            if (a.moves<=K) {
                min = Math.min(min, Math.abs(a.num-M));
            }
        }
        pw.println(min);
        pw.close();
    }
}
final class Ans {
    int num;
    int moves;
    public Ans(int _num, int _m) {
        this.num=_num;
        this.moves=_m;
    }
}