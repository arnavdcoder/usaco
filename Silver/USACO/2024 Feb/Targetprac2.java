import java.util.*;
import java.io.*;

public class Targetprac2 {
    public static void main(String[] args) throws IOException {
        //tcg();
        IO io = new IO();
        int T = io.intl();
        Multiset<Long> pos, neg;
        pos = new Multiset<>();
        neg = new Multiset<>();
        ArrayList<Point> tr, br;
        tr = new ArrayList<>();
        br = new ArrayList<>();
        ArrayList<Integer> l;
        l = new ArrayList<>();
        for (int u=0;u<T;u++) {
            io.newLine();
            int N = io.nextInt();
            int x1 = io.nextInt();
            for (int i=0;i<N;i++) {
                io.newLine();
                int y1 = io.nextInt();
                int y2 = io.nextInt();
                int x2 = io.nextInt();
                l.add(y1);
                l.add(y2);
                tr.add(new Point(x2, y2));
                br.add(new Point(x2, y1));
            }
            io.newLine();
            for (int i=0;i<4*N;i++) {
                long s = io.nextLong();
                if (s>0) pos.add(s);
                else neg.add(s);
            }
            Collections.sort(l);
            int ind = 0;
            while (ind<l.size() && tr.size()<neg.fullSize()) 
                tr.add(new Point(x1, l.get(ind++)));
            while (ind<l.size())
                br.add(new Point(x1, l.get(ind++)));
            l.clear();
            if (tr.size()!=neg.fullSize() || br.size()!=pos.fullSize()) {
                io.println(-1);
                pos.clear();
                neg.clear();
                br.clear();
                tr.clear();
                continue;
            }
            //Top Right - Negative Slopes
            long lo = -1000000000000000000L;
            for (Point p : tr) lo = Math.max(lo, p.y);
            long hi = 1000000000L;
            long min_neg = 0;
            while (lo<=hi) {
                long b = (lo+hi)/2;
                //System.out.println(b);
                boolean works = true;
                Multiset<Long> demo = neg.clone();
                for (Point p : tr) {
                    long minSlope = (p.y-b)/p.x;
                    if (demo.ceil(minSlope)==null) {works = false; break;}
                    else demo.remove(demo.ceil(minSlope));
                }
                if (works) {
                    min_neg = b;
                    hi = b-1;
                } else lo = b+1;
            }
            tr.clear();
            neg.clear();
            //System.out.println();
            //Bottom Right - Positive Slopes
            lo = -1000000000000000000L;
            hi = 1000000000L;
            for (Point p : br) hi = Math.max(hi, p.y);
            long max_pos = 0;
            while (lo<=hi) {
                long b = (lo+hi)/2;
                //System.out.println(b);
                boolean works = true;
                Multiset<Long> demo = pos.clone();
                for (Point p : br) {
                    long maxSlope = (p.y-b)/p.x;
                    if (demo.floor(maxSlope)==null) {works = false; break;}
                    else demo.remove(demo.floor(maxSlope));
                }
                if (works) {
                    max_pos = b;
                    lo = b+1;
                } else hi = b-1;
            }
            pos.clear();
            br.clear();
            io.println(min_neg - max_pos);
        }
        io.printAll();
        io.closein();
    }
    public static void tcg() {
        System.out.println(1);
        int N = random(2, 4);
        int x1 = random(2, 3);
        System.out.println(N + " " + x1);
        for (int i=0;i<N;i++) {
            System.out.println(random(2, 4) + " " + random(5, 7) + " " + random(5, 7));
        }
        for (int i=0;i<4*N;i++) {
            int x = random(-4, 4);
            while (x==0) x=random(-4, 4);
            System.out.print(x + " ");
        }
        System.out.println();
    }
    public static int random(int a, int b) {
        return (int)(Math.random()*(b-a+1))+a;
    }
}
class Point {
    long x, y;
    public Point(int a, int b) {
        x = a;
        y = b;
    }
    public long yint(long m) {
        return y-m*x;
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
class Multiset<T> {
    TreeMap<T, Integer> map;
    int fullSize;
    public Multiset() {
        map = new TreeMap<>();
        fullSize = 0;
    }
    public Multiset(TreeMap<T, Integer> og) {
        map = (TreeMap<T, Integer>)og.clone();
    }
    public Multiset(Comparator<T> comp) {
        map = new TreeMap<>(comp);
        fullSize = 0;
    }
    public Multiset<T> clone() {
        Multiset<T> m = new Multiset<>(map);
        m.setFullSize(fullSize);
        return m;
    }
    public int size() {
        return map.size();
    }
    public void clear() {
        map.clear();
        fullSize = 0;
    }
    public void add(T element) {
        if (map.containsKey(element)) map.put(element, map.get(element)+1);
        else map.put(element, 1);
        fullSize++;
    }
    public void remove(T element) {
        if (map.get(element)>1) map.put(element, map.get(element)-1);
        else map.remove(element);
        fullSize--;
    }
    public int getFreq(T element) {
        return map.get(element);
    }
    public T floor(T element) {
        return map.floorKey(element);
    }
    public T lower(T element) {
        return map.lowerKey(element);
    }
    public T higher(T element) {
        return map.higherKey(element);
    }
    public T ceil(T element) {
        return map.ceilingKey(element);
    }
    public Set<T> keys() {
        return map.keySet();
    }
    public int fullSize() {
        return fullSize;
    }
    public void setFullSize(int f) {
        fullSize = f;
    }
    public boolean contains(int val) {
        return map.containsKey(val);
    }
}