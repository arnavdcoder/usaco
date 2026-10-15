import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        TreeSet<Card> Arr = new TreeSet<Card>();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long K = Long.parseLong(st.nextToken());
            Arr.clear();
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                long x = Long.parseLong(st.nextToken());
                Arr.add(new Card(i+1, x));
            }
            
        }
        pw.close();
        br.close();
    }
}
final class Card implements Comparable<Card> {
    int val;
    long num;
    public Card(int a, long b) {
        this.val = a;
        this.num = b;
    }
    public int compareTo(Card c) {
        return Long.compare(num, c.num);
    }
}