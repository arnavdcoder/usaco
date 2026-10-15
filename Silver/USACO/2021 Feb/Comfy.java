import java.util.*;
import java.io.*;

public class Comfy {
    static int [] dx = {0,1,-1,0,0};
    static int [] dy = {0,0,0,1,-1};
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int N = io.intl();
        int len = 1500;
        int [][] grid = new int[2*len][2*len];
        int added = 0;
        int [][] pos = new int[N][2];
        for (int i=0;i<N;i++) pos[i] = io.readInts(2);
        for (int i=0;i<N;i++) {
            int x = pos[i][0]+len; int y = pos[i][1]+len;
            if (grid[x][y]==2) added--;
            grid[x][y] = 1;
            added = solve(grid, x, y, added);
            io.println(added);
        }
        io.printAll();
        io.closein();
    }
    public static int solve(int[][] grid, int x, int y, int ogans) {
        if (grid[x][y]==0) return ogans;
        int ans = ogans;
        for (int i=0;i<dx.length;i++) {
            int modx = x+dx[i]; int mody = y+dy[i];
            if (inGrid(grid, modx, mody) && isComfy(grid, modx, mody)) {
                ans=makeBetter(grid, modx, mody, ans);
            }
        }
        return ans;
    }
    public static boolean inGrid(int [][] grid, int x, int y) {
        return x>=0 && x<grid.length && y>=0 && y<grid[0].length;
    }
    public static boolean isComfy(int[][] grid, int x, int y) {
        if (grid[x][y]==0) return false;
        int n = 0;
        for (int i=1;i<dx.length;i++) {
            int modx = x+dx[i]; int mody =y+dy[i];
            if (inGrid(grid, modx, mody) && grid[modx][mody]>0) n++;
        }
        return n==3;
    }
    public static int makeBetter(int[][] grid, int x, int y, int ogans) {
        for (int i=1;i<dx.length;i++) {
            int modx = x+dx[i]; int mody =y+dy[i];
            if (inGrid(grid, modx, mody) && grid[modx][mody]==0) {
                grid[modx][mody] = 2;
                return solve(grid, modx, mody, ogans+1);
            }
        }
        return ogans;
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