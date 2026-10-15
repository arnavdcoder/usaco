import java.util.*;
import java.io.*;

public class Cereal {
    public static void tcg() {
        int N = (int)(Math.random()*10) + 3;
        int M = (int)(Math.random()*2) + 3;
        System.out.println(N+" "+M);
        for (int i=0;i<N;i++) {
            int first = (int)(Math.random()*M) + 1;
            int second = (int)(Math.random()*M) + 1;
            while (second==first) second = (int)(Math.random()*M) + 1;
            System.out.println(first + " " + second);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("cereal.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("cereal.out"));
        //tcg();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Cow [] cows = new Cow[N];
        int [] taken = new int[M+1];
        Arrays.fill(taken, -1);
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            cows[i] = new Cow(i, Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
        int ans = 0;
        int [] toPrint = new int[N];
        for (int i=N-1;i>=0;i--) {
            if (ans<M) ans = f(ans, taken, cows, cows[i]);
            toPrint[i] = ans;
        }
        for (int x : toPrint) pw.println(x);
        pw.close();
        br.close();
    }
    public static int f(int ogans, int [] taken, Cow [] cows, Cow cur) {
        if (taken[cur.cer()]==-1) {
            taken[cur.cer()] = cur.ind;
            return ++ogans;
        } else if (taken[cur.cer()]>cur.ind) {
            int og = taken[cur.cer()];
            taken[cur.cer()] = cur.ind;
            return f(ogans, taken, cows, cows[og]);
        } else if (taken[cur.cer()]<cur.ind) {
            cur.levelUp();
            if (cur.cer()>0) return f(ogans, taken, cows, cur);
        }
        return ogans;
    }
}
class Cow {
    int ind, first, second, level;
    public Cow(int i, int a, int b) {
        ind = i;
        first = a;
        second = b;
        level = 1;
    }
    public void levelUp() {level++;}
    public int cer() {
        if (level==1) return first;
        if (level==2) return second;
        return -1;
    }
}