import java.util.*;
import java.io.*;

public class Mutliplayer {
    public static void main(String[] args) throws IOException {
        IO io = new IO("multimoo");
        int N = io.intl();
        int [][] board = new int[N][N];
        for (int i=0;i<N;i++) {
            board[i] = io.readInts(N);
        }
        io.closein();
        //Answer 1
        boolean [][] v = new boolean[N][N];
        int max1 = 0;
        Deque<Integer> q = new ArrayDeque<>();
        int [] dx = {1, -1, 0, 0};
        int [] dy = {0, 0, -1, 1};
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (v[i][j]) continue;
                int size = 0;
                q.add(N*i+j);
                v[i][j] = true;
                while (!q.isEmpty()) {
                    size++;
                    int pos = q.poll();
                    int x = pos/N;
                    int y = pos%N;
                    for (int k=0;k<dx.length;k++) {
                        if (inGrid(v, x+dx[k], y+dy[k]) && !v[x+dx[k]][y+dy[k]] && board[x+dx[k]][y+dy[k]]==board[i][j]) {
                            q.add(N*(x+dx[k])+y+dy[k]);
                            v[x+dx[k]][y+dy[k]] = true;
                        }
                    }
                }
                max1 = Math.max(size, max1);
                if (!Pair.map.containsKey(board[i][j]))
                    Pair.map.put(board[i][j], size);
                else 
                    Pair.map.put(board[i][j], Math.max(size, Pair.map.get(board[i][j])));
                
            }
        }
        io.println(max1);
        //Answer 2
        //Finding Possible Neighbors
        TreeSet<Pair> teams = new TreeSet<>();
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (i<N-1) teams.add(new Pair(board[i][j], board[i+1][j]));
                if (j<N-1) teams.add(new Pair(board[i][j], board[i][j+1]));
            }
        }
        //Calcing Answer
        int max2 = 0;
        long iters = 0;
        for (Pair p : teams) {
            v = new boolean[N][N];
            for (int i=0;i<N;i++) {
                for (int j=0;j<N;j++) {
                    if (iters++>2*10e8) break;
                    if (v[i][j] || !(board[i][j]==p.sm || board[i][j]==p.bi)) continue;
                    int size = 0;
                    q.add(N*i+j);
                    v[i][j] = true;
                    while (!q.isEmpty()) {
                        size++;
                        int pos = q.poll();
                        int x = pos/N;
                        int y = pos%N;
                        for (int k=0;k<dx.length;k++) {
                            if (inGrid(v, x+dx[k], y+dy[k]) && !v[x+dx[k]][y+dy[k]] && (board[x+dx[k]][y+dy[k]]==p.sm || board[x+dx[k]][y+dy[k]]==p.bi)) {
                                q.add(N*(x+dx[k])+y+dy[k]);
                                v[x+dx[k]][y+dy[k]] = true;
                            }
                        }
                    }
                    max2 = Math.max(size, max2);
                }
            }
        }
        io.println(max2);
        io.printAll();
    }
    public static boolean inGrid(boolean[][] grid, int x, int y) {
        return x>=0 && y>=0 && x<grid.length && y<grid[0].length;
    }
}
class Pair implements Comparable<Pair> {
    static TreeMap<Integer, Integer> map = new TreeMap<>();
    int sm, bi;
    public Pair(int a, int b) {
        sm = Math.min(a, b);
        bi = Math.max(a, b);
    }
    public int compareTo(Pair p) {
        return Integer.compare(map.get(p.bi)+map.get(p.sm), map.get(bi)+map.get(sm));
    }
    public boolean equals(Pair p) {
        return sm==p.sm && bi==p.bi;
    }
    public String toString() {
        return sm+" "+bi;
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