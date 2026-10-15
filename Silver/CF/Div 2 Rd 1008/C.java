import java.util.*;
import java.io.*;
 
public class C {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        for (int u=0;u<T;u++) {
            int N = io.intl();
            long [] a = io.readLongs(2*N);
            TreeSet<Long> has = new TreeSet<>();
            Arrays.sort(a);
            for (long x : a) has.add(x);
            long [] ans = new long[2*N+1];
            int r = a.length-1;
            int l = r/2;
            int ind = 1;
            long sum = 0;
            while (ind<ans.length) {
                ans[ind++] = a[r];
                ans[ind++] = a[l];
                sum+=a[r--];
                sum-=a[l--];
            }
            if (sum==ans[1]) {
                for (int i=1;i<ans.length-1;i++) {
                    long newSum = sum-2*Math.max(ans[i], ans[i+1])+2*Math.min(ans[i], ans[i+1]);
                    if (!has.contains(newSum) && newSum>0) {
                        sum = newSum;
                        long hold = ans[i];
                        ans[i] = ans[i+1];
                        ans[i+1] = hold;
                    }
                }
            }
            ans[0] = sum;
            StringBuilder toPrint = new StringBuilder();
            toPrint.append(ans[0]);
            for (int i=1;i<ans.length;i++) toPrint.append(" "+ans[i]);
            io.println(toPrint);
        }
        io.printAll();
        io.closein();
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