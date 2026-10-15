import java.util.*;
import java.io.*;

public class Loanrepayment {
    public static void main(String[] args) throws IOException {
        IO io = new IO("loan");
        long [] arr = io.readLongs(3);
        io.closein();
        long N = arr[0];
        long K = arr[1];
        long M = arr[2];
        long lo = 1;
        long hi = N;
        long X = 0;
        while (lo<=hi) {
            long mid = (lo+hi)/2;
            if (check(N, K, M, mid)) {
                X = mid;
                lo = mid+1;
            } else hi = mid - 1;
        }
        io.println(X);
        io.printAll();
    }
    public static boolean check(long N, long K, long M, long X) {
        long rem = N;
        long days = K;
        while (rem>0 && days>0) {
            long Y = rem/X;
            if (Y<M) {
                rem-=M*days;
                days = 0;
                break;
            }
            long remainder = rem%X;
            long times = remainder/Y + 1;
            if (times>days) times = days;
            rem-=Y*times;
            days-=times;
        }
        return rem<=0;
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
    public void newLine() throws IOException {
        st = new StringTokenizer(br.readLine());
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
    public void println(String s) {
        pw.println(s);
    }
    public void println(int s) {
        pw.println(s);
    }
    public void println(long s) {
        pw.println(s);
    }
    public void println(double s) {
        pw.println(s);
    }
    public void println(char s) {
        pw.println(s);
    }
    public void closein() throws IOException {
        br.close();
    }
    public void printAll() {
        pw.close();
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