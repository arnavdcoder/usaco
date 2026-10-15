import java.util.*;
import java.io.*;

public class Clocktree {
    public static void main(String[] args) throws IOException {
        String file = "clocktree";
        IO io = new IO(file);
        int N = io.intl();
        int [] clocks = io.readInts(N);
        for (int i=0;i<N;i++) clocks[i]%=12;
        Node [] a = new Node[N];
        for (int i=0;i<N;i++) a[i] = new Node(i, clocks[i]);
        for (int i=0;i<N-1;i++) {
            int [] input = io.readInts(2);
            input[0]--; input[1]--;
            a[input[0]].adj.add(input[1]);
            a[input[1]].adj.add(input[0]);
        }
        io.closein();
        int ans = 0;
        for (int i=0;i<N;i++) if (a[i].adj.size()==1) a[i].leaf = true;
        for (int i=0;i<N;i++) {
            if (solve(a, N, i)) ans++;
            int j = 0;
            for (Node x : a) x.clock = clocks[j++];
        }
        io.println(ans);
        io.printAll();
    }
    public static boolean solve(Node[] a, int N, int i) {
        boolean [] v = new boolean[N];
        Deque<Integer> q = new ArrayDeque<>();
        q.add(i);
        v[i] = true;
        a[i].par = i;
        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int nei : a[cur].adj) {
                if (!v[nei]) {
                    v[nei] = true;
                    a[nei].par = cur;
                    q.add(nei);
                }
            }
        }
        for (int per : a[i].adj) {
            endAtStart(i, per, a, N);
            v[0] = true;
        }
        boolean works = a[i].clock==1 || a[i].clock == 0;
        int ind = 0;
        while (works && ind<N) {
            if (ind==i) {
                ind++;
                continue;
            }
            works&=a[ind++].clock==0;
        }
        return works;
    }
    public static void endAtDest(int start, int dest, Node[] a, int N) {
        a[dest].move((12-a[start].clock) + 1);
        a[start].clock = 0;
    }
    public static void endAtStart(int start, int dest, Node[] a, int N) {
        if (!a[dest].leaf) {
            a[dest].move(1);
            for (int sub : a[dest].adj) {
                if (sub!=a[dest].par) endAtStart(dest, sub, a, N);
            }
            endAtDest(dest, start, a, N);
        } else {
            a[start].move(12-a[dest].clock);
            a[dest].clock = 0;
        }
    }
    static class Node {
        int id;
        int clock;
        int par;
        boolean leaf;
        TreeSet<Integer> adj;
        public Node(int i) {
            id = i;
            adj = new TreeSet<>();
        }
        public Node(int i, int c) {
            id = i;
            adj = new TreeSet<>();
            clock = c%12;
        }
        public void move(int t) {
            clock+=t;
            clock%=12;
        }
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