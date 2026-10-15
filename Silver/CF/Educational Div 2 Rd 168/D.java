import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        long [] vals;
        int [] pars;
        Node [] a;
        for (int u=0;u<T;u++) {
            int N = io.intl();
            vals = io.readLongs(N);
            pars = io.readInts(N-1);
            a = new Node[N];
            long highest = 0;
            for (int i=0;i<N;i++) {
                if (i==0) 
                    a[i] = new Node(i, vals[i], i);
                 else
                    a[i] = new Node(i, vals[i], pars[i-1]-1);
            }
            for (int i=1;i<N;i++) {
                highest+=vals[i];
                a[pars[i-1]-1].adj.add(i);
                
            }
            highest/=N-1;
            long lo = 0;
            long hi = highest;
            long ans = 0;
            while (lo<=hi) {
                long mid = (lo+hi)/2;
                if (check(a, mid)) {
                    ans = mid;
                    lo = mid+1;
                } else hi = mid-1;
            }
            io.println(vals[0]+ans);
        }
        io.printAll();
        io.closein();
    }
    public static boolean check(Node [] a, long min) {
        Deque<Pair> q = new ArrayDeque<>();
        q.push(new Pair(0, 0L));
        while (!q.isEmpty()) {
            Pair p = q.pop();
            int cur = p.ind;
            long dec = p.dec;
            a[cur].val+=p.dec;
            if (cur!=0 && a[cur].val<min && a[cur].adj.size()>0) {
                dec+=a[cur].val-min;
                a[cur].val = min;
                if (dec<-1e10) {
                    for (Node x : a) x.reset();
                    return false;
                }
            }
            for (int sub : a[cur].adj) {
                q.push(new Pair(sub, dec));
            }
        }
        boolean works = true;
        for (Node x : a) works&= x.val>=min || x.ind==0;
        for (Node x : a) x.reset();
        return works;
    }
}
class Pair {
    int ind;
    long dec;
    public Pair(int i, long l) {
        ind = i;
        dec = l;
    }
}
class Node {
    int ind;
    long ogVal, val;
    int par;
    TreeSet<Integer> adj;
    public Node(int i, long oVal, int par) {
        ind = i;
        val = oVal;
        ogVal = oVal;
        this.par = par;
        adj = new TreeSet<>();
    }
    public void reset() {
        val = ogVal;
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