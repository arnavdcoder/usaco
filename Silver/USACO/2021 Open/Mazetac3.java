import java.io.*;
import java.util.*;

public class Mazetac3 {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int N = io.intl();
        boolean [][][] states = new boolean [pow3(9)][N][N];
        Move [][] field = new Move[N][N];
        int startx = 0; int starty = 0;
        for (int i=0;i<N;i++) {
            String line = io.newLine().next();
            for (int j=0;j<N;j++) {
                field[i][j] = new Move(line.charAt(3*j), line.charAt(3*j+1), line.charAt(3*j+2));
                if (field[i][j].start) {
                    startx = i;
                    starty = j;
                }
            }
        }
        io.closein();
        TreeSet<Integer> ans = new TreeSet<>();
        int [][] board = new int[3][3];
        dfs(states, field, board, startx, starty);
        for (int i=0;i<states.length;i++) {
            boolean reached = false;
            for (int j=0;j<states[0].length;j++) {
                for (int k=0;k<states[0][0].length;k++) {
                    if (states[i][j][k]) {
                        reached = true;
                        break;
                    }
                }
            }
            if (reached) {
                int newI = i;
                board = new int[3][3];
                for (int j=2;j>=0;j--) {
                    for (int k=2;k>=0;k--) {
                        board[j][k] = newI/pow3(3*j+k);
                        newI-=board[j][k]*pow3(3*j+k);
                    }
                }
                if (hasMoo(board)) ans.add(i);
            }
        }
        io.println(ans.size());
        io.printAll();
    }
    public static void dfs(boolean [][][] states, Move[][] field, int [][] board, int x, int y) {
        if (field[x][y].val!=0) {
            if (board[field[x][y].x][field[x][y].y]==0) {
                board[field[x][y].x][field[x][y].y]=field[x][y].val;
            }
        }
        if (states[boardToNum(board)][x][y]) return;
        states[boardToNum(board)][x][y] = true;
        if (hasMoo(board)) return;
        int [] dx = {1, -1, 0, 0};
        int [] dy = {0, 0, 1, -1};
        for (int i=0;i<dx.length;i++) {
            int newx = x+dx[i];
            int newy = y+dy[i];
            if (inGrid(field, newx, newy) && !field[newx][newy].wall) {
                int[][] board2 = new int[3][3];
                for (int j=0;j<3;j++) for (int k=0;k<3;k++) board2[j][k] = board[j][k];
                dfs(states, field, board2, newx, newy);
            }
        }
    }
    public static boolean inGrid(Object [][] field, int x, int y) {
        return x>=0 && y>=0 && x<field.length && y<field[0].length;
    }
    public static int boardToNum(int [][] board) {
        int res = 0;
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                res+=board[i][j]*pow3(3*i+j);
            }
        }
        return res;
    }
    public static int pow3(int x) {
        int res = 1;
        for (int i=0;i<x;i++) res*=3;
        return res;
    }
    public static boolean has1Moo(int[][] grid) {
        int cnt = 0;
        int one, two, thr;
        one = grid[0][0]; two = grid[0][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[1][0]; two = grid[1][1]; thr = grid[1][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[2][0]; two = grid[2][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][0]; two = grid[1][0]; thr = grid[2][0];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][1]; two = grid[1][1]; thr = grid[2][1];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][2]; two = grid[1][2]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][0]; two = grid[1][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[2][0]; two = grid[1][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        return cnt==1;
    }
    public static boolean hasMoo(int[][] grid) {
        int cnt = 0;
        int one, two, thr;
        one = grid[0][0]; two = grid[0][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[1][0]; two = grid[1][1]; thr = grid[1][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[2][0]; two = grid[2][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][0]; two = grid[1][0]; thr = grid[2][0];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][1]; two = grid[1][1]; thr = grid[2][1];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][2]; two = grid[1][2]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[0][0]; two = grid[1][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        one = grid[2][0]; two = grid[1][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2) cnt++;
        if (one==2 && two==2 && thr==1) cnt++;
        return cnt>0;
    }
}
class Move {
    boolean start, nothing, wall;
    int val, x, y;
    public Move(char a, char b, char c) {
        val = 0;
        if (a=='B') start = true;
        else if (a=='#') wall = true;
        else if (a=='.') nothing = true;
        else if (a=='M') val = 1;
        else if (a=='O') val = 2;
        x = b-'1';
        y = c-'1';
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