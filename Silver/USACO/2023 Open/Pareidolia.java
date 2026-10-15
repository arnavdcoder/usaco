import java.util.*;
import java.io.*;

public class Pareidolia {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        String S = io.newLine().next();
        int stage = 1;
        ArrayList<Pair> sections = new ArrayList<>();
        long ans = 0;
        for (int i=0;i<S.length();i++) {
            boolean cycled = false;
            int start = i;
            int end = S.length()-1;
            int fc = end;
            char looking = getChar(stage);
            while (i<S.length()) {
                if (S.charAt(i)==looking) {
                    if (cycled) {
                        end = --i;
                        break;
                    }
                    if (++stage==7) {
                        stage = 1;
                        cycled = true;
                        fc = i;
                    }
                    looking = getChar(stage);
                }
                i++;
            }
            sections.add(new Pair(start, end, cycled, fc));
        }
        for (Pair p : sections) {
            //io.println(p);
            if (!p.complete) continue;
            //Find Earliest Best Start
            int i = p.finish;
            stage = 6;
            char looking = getChar(stage);
            int ostart = p.start;
            int oend = p.finish;
            while (i>p.start) {
                if (S.charAt(i)==looking) {
                    if (--stage==0) {
                        ostart = i;
                        break;
                    }
                    looking = getChar(stage);
                }
                i--;
            }
            ans+=(long)(ostart+1)*(S.length()-oend);
            //Finding the imbedded bessie
            int nstart = ostart;
            int nend = p.end;
            stage = 6;
            looking = getChar(stage);
            i = nend;
            while (i>ostart) {
                if (S.charAt(i)==looking) {
                    if (stage==6) {
                        nend = i;
                    }
                    if (--stage==0) {
                        nstart = i;
                        break;
                    }
                    looking = getChar(stage);
                }
                i--;
            }
            ans+=(long)(nstart-ostart)*(S.length()-nend);
        }
        io.println(ans);
        io.printAll();
    }
    public static char getChar(int stage) {
        switch(stage) {
            case 1:
                return 'b';
            case 2:
            case 6:
                return 'e';
            case 3:
            case 4:
                return 's';
            case 5:
                return 'i';
            default:
                return '#';
        }
    }
}
class Pair {
    int start;
    int finish;
    int end;
    boolean complete;
    public Pair(int s, int e, boolean c, int fc) {
        start =s;
        end = e;
        complete =c;
        finish = fc;
    }
    public String toString() {
        return start+" "+finish+" "+end+(complete?" Good" : " Bad");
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