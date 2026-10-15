import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        for (int u=0;u<T;u++) {
            int N = io.intl();
            int [] a = io.readInts(N);
            boolean mod5 = false;
            boolean other = false;
            for (int x : a) {
                if (x%5==0) mod5 = true;
                else other = true;
            }
            if (mod5 && other) { io.println("nO");}
            else if (mod5) {
                for (int i=0;i<N;i++) a[i]+=a[i]%10;
                int first = a[0];
                boolean works = true;
                for (int i=1;i<N;i++) works&=a[i]==first;
                io.println(works ? "yEs" : "nO");
            } else {
                int [] uds = {2, 4, 6, 8};
                for (int ud : uds) {
                    for (int i=0;i<N;i++) {
                        while (a[i]%10!=ud) a[i]+=a[i]%10;
                    }
                }
                int first = a[0];
                boolean works = true;
                for (int x : a) {
                    works&=(first-x)%20==0;
                }
                io.println(works ? "yEs" : "nO");
            }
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