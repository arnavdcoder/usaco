import java.util.*;
import java.io.*;
public class Snowboots {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("snowboots.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("snowboots.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        Boot.N = N;
        int B = Integer.parseInt(st.nextToken());
        boolean [][] states = new boolean[N][B];
        int [] a = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) a[i] = Integer.parseInt(st.nextToken());
        Boot [] b = new Boot[B];
        for (int i=0;i<B;i++) {
            st = new StringTokenizer(br.readLine());
            b[i] = new Boot(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
        br.close();
        State start = new State(0, 0);
        states[0][0] = true;
        ArrayDeque<State> dfs = new ArrayDeque<>();
        dfs.push(start);
        int ans = B;
        while (!dfs.isEmpty()) {
            State cur = dfs.pop();
            if (cur.ind==N-1) {
                ans = Math.min(ans, cur.boot);
                continue;
            }
            for (int i=cur.boot+1;i<B;i++) {
                if (a[cur.ind]<=b[i].snow && !states[cur.ind][i]) {
                    dfs.push(new State(cur.ind, i));
                    states[cur.ind][i] = true;
                }
            }
            for (int i=cur.ind;i<=Math.min(N-1, cur.ind+b[cur.boot].dist);i++) {
                if (a[i]<=b[cur.boot].snow && !states[i][cur.boot]) {
                    dfs.push(new State(i, cur.boot));
                    states[i][cur.boot] = true;
                }
            }
        }
        pw.println(ans);
        pw.close();
    }
}
class Boot {
    int snow, dist;
    static int N;
    int [] latest;
    public Boot(int s, int d) {
        snow = s;
        dist = d;
        latest = new int[N];
    }
}
class State {
    int ind, boot;
    public State(int i, int b) {
        ind = i;
        boot = b;
    }
}