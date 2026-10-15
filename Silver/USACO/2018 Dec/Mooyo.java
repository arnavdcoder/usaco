import java.util.*;
import java.io.*;

public class Mooyo {
    static int val = -1;
    public static void main(String[] args) throws IOException {
        String file = "mooyomooyo";
        IO io = new IO(file);
        int N = io.newLine().nextInt();
        int K = io.nextInt();
        int [][] a = new int[N][10];
        for (int i=0;i<N;i++) {
            String S = io.newLine().next();
            for (int j=0;j<10;j++) a[i][j] = S.charAt(j) - '0';
        }
        io.closein();
        boolean changed = true;
        while (changed) {
            changed = false;
            boolean [][] v = new boolean[N][10];
            for (int i=0;i<N;i++) {
                for (int j=0;j<10;j++) {
                    if (!v[i][j] && search(a, v, i, j)>=K) {
                        set(a, v, i, j);
                        changed = true;
                    }
                }
            }
            shift(a);
        }
        for (int i=0;i<N;i++) {
            StringBuilder line = new StringBuilder();
            for (int j=0;j<10;j++) line.append(a[i][j]);
            io.println(line);
        }
        io.printAll();
    }
    public static void shift(int [][] a) {
        for (int j=0;j<a[0].length;j++) {
            int shift = 0;
            for (int i=a.length-1;i>=0;i--) {
                while (i>=0 && a[i][j]==val) {shift++; i--;}
                if (i<0) break;
                a[i+shift][j] = a[i][j];
                if (shift!=0) a[i][j] = 0;
            }
            for (int i=0;i<a.length;i++) {
                if (a[i][j]==val) a[i][j] = 0;
            }
        }
    }
    public static int search(int [][] a, boolean [][] v, int x, int y) {
        if (a[x][y]==0) return 0;
        int ccSize = 1;
        v[x][y] = true;
        int num = a[x][y];
        int modx = x-1; int mody = y;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && !v[modx][mody]) {
            ccSize+=search(a, v, modx, mody);
        }
        modx+=2;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && !v[modx][mody]) {
            ccSize+=search(a, v, modx, mody);
        }
        modx--;mody--;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && !v[modx][mody]) {
            ccSize+=search(a, v, modx, mody);
        }
        mody+=2;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && !v[modx][mody]) {
            ccSize+=search(a, v, modx, mody);
        }
        return ccSize;
    }
    public static void set(int [][] a, boolean [][] v, int x, int y) {
        if (a[x][y]==0) return;
        int num = a[x][y];
        a[x][y] = val;
        int modx = x-1; int mody = y;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && v[modx][mody]) {
            set(a, v, modx, mody);
        }
        modx+=2;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && v[modx][mody]) {
            set(a, v, modx, mody);
        }
        modx--;mody--;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && v[modx][mody]) {
            set(a, v, modx, mody);
        }
        mody+=2;
        if (modx>=0 && modx<a.length && mody>=0 && mody<a[0].length && a[modx][mody]==num && v[modx][mody]) {
            set(a, v, modx, mody);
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