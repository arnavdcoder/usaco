import java.util.*;
import java.io.*;

public class Mazetac2 {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int N = io.intl();
        int [][] field = new int[N][N];
        int startx = 0; int starty = 0;
        for (int i=0;i<N;i++) {
            String line = io.newLine().next();
            for (int j=0;j<N;j++) {
                field[i][j] = detVal(line.charAt(3*j), line.charAt(3*j+1), line.charAt(3*j+2));
                if (field[i][j]==20) {
                    startx = i;
                    starty = j;
                }
            }
        }
        io.closein();
        //M - 1 | O - 2 | . - O
        int [][][] posGrid = new int[3*3*3*3*3*3*3*3*3][3][3];
        for (int i=0;i<3*3*3*3*3*3*3*3*3;i++) {
            int newI =i;
            for (int j=2;j>=0;j--) {
                for (int k=2;k>=0;k--) {
                    posGrid[i][j][k] = newI/pow3(3*j+k);
                    newI-=pow3(3*j+k)*posGrid[i][j][k];
                }
            }
        }
        int wall = 19;
        int nothing = 18;
        int start = 20;
        int[] dx = {0, 1, -1, 0, 0};
        int[] dy = {0, 0, 0, 1, -1};
        int ans = 0;
        for (int [][]last : posGrid) {
            if (!has1Moo(last)) continue;
            ArrayList<Integer> holdPoints = new ArrayList<>();
            int lastMooPoint = -1;
            int [][] boardNow = new int[3][3];
            ArrayList<Integer> keyPoints = keyPoints(last);
            Deque<Integer> q = new ArrayDeque<>();
            boolean[][] v = new boolean[N][N];
            q.add(startx*N+starty);
            v[startx][starty] = true;
            while (!q.isEmpty()) {
                int pos = q.poll();
                int x = pos/N;
                int y = pos%N;
                boolean canProceed = true;
                if (field[x][y]==nothing || field[x][y]==start) {
                    process(q, field, x, y, v, wall, dx, dy, N);
                    continue;
                }
                int bpos = field[x][y];
                int val = field[x][y]<9 ? 1 : 2;
                if (val==2) bpos-=9;
                if (get(last, bpos)!=val) {
                    if (get(boardNow, bpos)==0) canProceed = false;
                    if (canProceed) {
                        process(q, field, x, y, v, wall, dx, dy, N);
                    } else holdPoints.add(pos);
                } else {
                    if (keyPoints.size()==1 && countDif(boardNow, last)>1) {
                        lastMooPoint = field[x][y];
                    } else {
                        set(boardNow, bpos, val);
                        if (keyPoints.contains(bpos)) keyPoints.remove(keyPoints.indexOf(bpos));
                        process(q, field, x, y, v, wall, dx, dy, N);
                        for (int point : holdPoints) {
                            int holdx = point/N;
                            int holdy = point%N;
                            int holdbpos = field[holdx][holdy];
                            int holdval = field[holdx][holdy]<9 ? 1 : 2;
                            if (holdval==2) holdbpos-=9;
                            if (get(boardNow, holdbpos)==get(last, holdbpos) && get(last, holdbpos)!=0)
                                process(q, field, holdx, holdy, v, wall, dx, dy, N);
                        }
                        if (lastMooPoint!=-1 && countDif(boardNow, last)==1) {
                            int lastval = lastMooPoint<9 ? 1 : 2;
                            if (lastval==2) lastMooPoint-=9;
                            set(boardNow, lastMooPoint, lastval);
                            if (keyPoints.contains(bpos)) keyPoints.remove(bpos);
                            break;
                        }
                    }
                }
            }
            if (countDif(last, boardNow)==0) {
                ans++;
                //for (int [] a : last) io.println(Arrays.toString(a));
                //io.println("");
            }
        }
        io.println(ans);
        io.printAll();
    }
    public static int countDif(int[][] one, int [][] two) {
        int dif = 0;
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                if (one[i][j]!=two[i][j]) dif++;
            }
        }
        return dif;
    }
    public static void process(Deque<Integer> q, int [][] field, int x, int y, boolean [][] v, int wall, int [] dx, int [] dy, int N) {
        for (int i=1;i<dx.length;i++) {
            if (!inGrid(field, x+dx[i], y+dy[i]) || field[x+dx[i]][y+dy[i]]==wall || v[x+dx[i]][y+dy[i]]) continue;
            q.add(N*(x+dx[i])+y+dy[i]);
            v[x+dx[i]][y+dy[i]] = true;
        }
    }
    public static boolean inGrid(int[][]grid, int x, int y) { 
        return x>=0 && y>=0 && x<grid.length && y<grid[0].length;
    }
    public static int pow3(int x) {
        int res = 1;
        for (int i=0;i<x;i++) res*=3;
        return res;
    }
    public static int detVal(char a, char b, char c) {
        int ans = 0;
        if (a=='O') ans+=9;
        else if (a=='#') return 19;
        else if (a=='.') return 18;
        else if (a=='B') return 20;
        ans+=(b-'1')*3;
        ans+=c-'1';
        return ans;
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
    public static ArrayList<Integer> keyPoints(int[][] grid) {
        ArrayList<Integer> keyp = new ArrayList<>();
        int one, two, thr;
        one = grid[0][0]; two = grid[0][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(0);
            keyp.add(1);
            keyp.add(2);
        }
        one = grid[1][0]; two = grid[1][1]; thr = grid[1][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(3);
            keyp.add(4);
            keyp.add(5);
        }
        one = grid[2][0]; two = grid[2][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(6);
            keyp.add(7);
            keyp.add(8);
        }
        one = grid[0][0]; two = grid[1][0]; thr = grid[2][0];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(0);
            keyp.add(3);
            keyp.add(6);
        }
        one = grid[0][1]; two = grid[1][1]; thr = grid[2][1];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(1);
            keyp.add(4);
            keyp.add(7);
        }
        one = grid[0][2]; two = grid[1][2]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(2);
            keyp.add(5);
            keyp.add(8);
        }
        one = grid[0][0]; two = grid[1][1]; thr = grid[2][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(0);
            keyp.add(4);
            keyp.add(8);
        }
        one = grid[2][0]; two = grid[1][1]; thr = grid[0][2];
        if (one==1 && two==2 && thr==2 || one==2 && two==2 && thr==1) {
            keyp.add(2);
            keyp.add(4);
            keyp.add(6);
        }
        return keyp;
    }
    public static int get(int[][] grid, int ind) {
        int x = ind/grid.length;
        int y = ind%grid[0].length;
        return grid[x][y];
    }
    public static boolean set(int[][] grid, int ind, int val) {
        int x = ind/3;
        int y = ind%3;
        if (grid[x][y] == 0) grid[x][y] = val;
        else return false;
        return true;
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