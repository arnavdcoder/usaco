/*import java.util.*;
import java.io.*;

public class Interbet {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int N = io.newLine().nextInt();
        int K = io.nextInt();
        int [] lens = io.readInts(N);
        io.closein();
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        ArrayList<Ev> events = new ArrayList<Ev>();
        Ev start = new Ev(0);
        for (int i=0;i<K;i++) {
            pq.add(new Pair(lens[i], i));
            start.add(i);
        }
        //events.add(start);
        int ind = K;
        long ans = 0;
        int bfarm = -1;
        boolean quedar = true;
        while (!pq.isEmpty() && quedar) {
            Ev now = new Ev(pq.peek().t);
            while (!pq.isEmpty() && pq.peek().t==now.t) {
                now.add(pq.poll().f);
            }
            for (int farmer : now.fs) {
                if (ind==N) {
                    ans = now.t; 
                    quedar = false; 
                    bfarm = farmer;
                    break;
                }
                pq.add(new Pair(now.t+lens[ind++], farmer));
            }
            events.add(now);
        }
        io.println(ans);
        Collections.sort(events);
        TreeSet<Integer> goodfarmers = new TreeSet<>();
        goodfarmers.add(bfarm);
        for (Ev e : events) {
            TreeSet<Integer> iter, check;
            if (e.fs.size()<goodfarmers.size()) {
                iter = e.fs;
                check = goodfarmers;
            } else {
                iter = goodfarmers;
                check = e.fs;
            }
            for (int x : iter) {
                if (check.contains(x)) {
                    goodfarmers.addAll(e.fs);
                    break;
                }
            }
        }
        StringBuilder strans = new StringBuilder();
        for (int i=0;i<K;i++) {
            if (goodfarmers.contains(i)) strans.append("1");
            else strans.append("0");
        }
        io.println(strans);
        io.printAll();
    }
}
class Pair implements Comparable<Pair> {
    long t;
    int f;
    public Pair(long t, int c) {
        this.t = t;
        this.f = c;
    }
    public int compareTo(Pair p) { return Long.compare(t, p.t); }
}
class Ev implements Comparable<Ev> {
    long t;
    TreeSet<Integer> fs;
    public Ev(long time) {
        t = time;
        fs = new TreeSet<>();
    }
    public void add(int x) {
        fs.add(x);
    }
    public int compareTo(Ev e) {
        return Long.compare(e.t, t);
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
}*/