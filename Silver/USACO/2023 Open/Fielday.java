import java.util.*;
import java.io.*;

public class Fielday {
    static int C;
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        C = io.newLine().nextInt();
        int N = io.nextInt();
        Deque<Trip> q = new ArrayDeque<>();
        int [] given = new int[N];
        for (int i=0;i<N;i++) {
            int [] input = toBinary(io.newLine().next());
            given[i] = input[0];
            q.add(new Trip(input[1], 0));
        }
        int [] dist = new int[pow2(C)];
        for (int i=0;i<dist.length;i++) dist[i] = 100;
        boolean [] v = new boolean[pow2(C)];
        while (!q.isEmpty()) {
            Trip t = q.poll();
            dist[t.num] = Math.min(dist[t.num], t.dist);
            TreeSet<Integer> adj = adj(t.num);
            for (int nei : adj) {
                if (!v[nei]) {
                    v[nei] = true;
                    q.add(new Trip(nei, t.dist+1));
                }
            }
        }
        for (int team : given) {
            io.println(C-dist[team]);
        }
        io.printAll();
    }
    public static int[] toBinary(String s) {
        int res = 0;
        int inv = 0;
        for (int i=0;i<C;i++) {
            if (s.charAt(i)=='G') res+=pow2(C-i-1);
            else inv+=pow2(C-i-1);
        }
        int [] ans = {res, inv};
        return ans;
    }
    public static int pow2(int pow) {
        int res = 1;
        for (int i=0;i<pow;i++) res*=2;
        return res;
    }
    public static TreeSet<Integer> adj(int x) {
        TreeSet<Integer> toReturn = new TreeSet<>();
        int newX = x;
        for (int i=0;i<C;i++) {
            if (newX%2==0) {
                toReturn.add(x+pow2(i));
            } else {
                toReturn.add(x-pow2(i));
            }
            newX>>=1;
        }
        return toReturn;
    }
}
class Trip {
    int num;
    int dist;
    public Trip(int n, int d) {
        num = n;
        dist = d;
    }
}
class IO {
    BufferedReader br;
    PrintWriter pw;
    StringTokenizer st;
    public IO() {
        br = new BufferedReader(new InputStreamReader(System.in));
        pw = new PrintWriter(System.out);
    }
    public IO(String file) throws IOException {
        br = new BufferedReader(new FileReader(file+".in"));
        pw = new PrintWriter(new FileWriter(file+".out"));
    }
    public IO newLine() throws IOException {
        st = new StringTokenizer(br.readLine());
        return this;
    }
    public int intl() throws IOException {
        return Integer.parseInt(br.readLine());
    }
    public long longl() throws IOException {
        return Long.parseLong(br.readLine());
    }
    public int nextInt() {
        return Integer.parseInt(st.nextToken());
    }
    public String next() {
        return st.nextToken();
    }
    public long nextLong() {
        return Long.parseLong(st.nextToken());
    }
    public IO println(Object s) {
        pw.println(s);
        return this;
    }
    public IO print(Object s) {
        pw.print(s);
        return this;
    }
    public IO closein() throws IOException {
        br.close();
        return this;
    }
    public IO printAll() {
        pw.close();
        return this;
    }
    public int [] readInts(int num) throws IOException {
        int [] read = new int[num];
        newLine();
        for (int i=0;i<num;i++) read[i] = nextInt();
        return read;
    }
    public long[] readLongs(int num) throws IOException {
        long [] read = new long[num];
        newLine();
        for (int i=0;i<num;i++) read[i] = nextLong();
        return read;
    }
    public int [] readIntsl(int num) throws IOException {
        int [] read = new int[num];
        for (int i=0;i<num;i++) read[i] = intl();
        return read;
    }
    public long [] readLongsl(int num) throws IOException {
        long [] read = new long[num];
        for (int i=0;i<num;i++) read[i] = longl();
        return read;
    }
}