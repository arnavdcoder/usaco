import java.util.*;
import java.io.*;

public class Multiplication {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long N = Long.parseLong(st.nextToken());
            int one = Integer.parseInt(st.nextToken());
            int two = Integer.parseInt(st.nextToken());
            int three = Integer.parseInt(st.nextToken());
            int four = Integer.parseInt(st.nextToken());
            int a = Math.min(one, two);
            int b = Math.max(one, two);
            int c = Math.min(three, four);
            int d = Math.max(three, four);
            ArrayList<Long> bessie = new ArrayList<>();
            ArrayList<Long> elsie = new ArrayList<>();
            bessie.add(N);
            elsie.add(N);
            boolean win = false;
            long ans = 0;
            while (getLast(bessie)>0 || getLast(elsie)>0) {
                if (!win) {
                    bessie.add(getLast(elsie)/a);
                    elsie.add((bessie.get(bessie.size()-2))/c);
                } else {
                    bessie.add((getLast(elsie))/b);
                    elsie.add((bessie.get(bessie.size()-2))/d);
                    ans+=bessie.get(bessie.size()-2)-getLast(bessie);
                }
                win = !win;
            }
            //pw.println(bessie);
            //pw.println(elsie);
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static long getLast(ArrayList<Long> arr) {
        return arr.get(arr.size()-1);
    }
}