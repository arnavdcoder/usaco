import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        TreeSet<Integer> psquares = new TreeSet<>();
        for (int i=0;i<450;i++) psquares.add(i*i);
        for (int u=0;u<T;u++) {
            int N = io.intl();
            int [] a = io.readInts(N);
            int [] xor_pref = new int[N+1];
            xor_pref[0] = 0;
            for (int i=0;i<N;i++) {
                xor_pref[i+1] = xor_pref[i]^a[i];
            }
            long ans = N*(N+1)/2;
            Multiset<Integer> looking = new Multiset<>();
            for (int i=0;i<N+1;i++) {
                for (int q : psquares) {
                    if (looking.map.containsKey(xor_pref[i]^q)) {
                        ans-=looking.getFreq(xor_pref[i]^q);
                    }
                }
                looking.add(xor_pref[i]);
            }
            io.println(ans);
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
}