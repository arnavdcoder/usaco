import java.util.*;
import java.io.*;

public class Testtubesgoat {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        Deque<Integer> one, two, givenone, giventwo;
        for (int u=0;u<T;u++) {
            int N = io.newLine().nextInt();
            int P = io.nextInt();
            int beak = 0;
            givenone = new ArrayDeque<>();
            giventwo = new ArrayDeque<>();
            String S = io.newLine().next();
            givenone.push(S.charAt(0)-'0');
            for (int i=1;i<N;i++) {
                if (S.charAt(i)!=S.charAt(i-1)) givenone.push(S.charAt(i)-'0');
            }
            String S1 = S;
            S = io.newLine().next();
            giventwo.push(S.charAt(0)-'0');
            for (int i=1;i<N;i++) {
                if (S.charAt(i)!=S.charAt(i-1)) giventwo.push(S.charAt(i)-'0');
            }
            StringBuilder moves = new StringBuilder();
            String S2 = S;
            one = givenone;
            two = giventwo;
            String twoVal = "2";
            String oneVal = "1";
            char oneFirst = S1.charAt(0);
            if (one.size()==1 && two.size()==1) {
                io.println(0);
                continue;
            } else if (one.size()+two.size()==3) {
                io.println(1);
                if (one.size()>two.size() && P>1) {
                    io.println("1 2");
                } else if (P>1) {
                    io.println("2 1");
                }
                continue;
            }
            if ((S1.charAt(0)-'0')==givenone.peek() && (S2.charAt(0)-'0')!=giventwo.peek()) {
                one = giventwo;
                two = givenone;
                twoVal = "1";
                oneVal = "2";
                oneFirst = S2.charAt(0);
            }
            int M = 0;
            while (two.size()>1) {
                if (two.peek()!=one.peek()) {
                    beak = two.peek();
                    moves.append(twoVal+" 3\n");
                } else {
                    beak = two.peek()==1 ? 2 : 1;
                    moves.append(twoVal+" " + oneVal+"\n");
                }
                M++;
                two.pop();
            }
            if (two.peek()!=one.peek()) {
                M++;
                if (beak==oneFirst-'0')
                    moves.append(twoVal+" 3\n");
                else {
                    moves.append("3 "+twoVal+"\n");
                    beak = beak==1 ? 2 : 1;
                }
            }
            while (one.size()>1) {
                if (one.peek()==beak) {
                    moves.append(oneVal+" 3\n");
                } else {
                    moves.append(oneVal+" " + twoVal+"\n");
                }
                M++;
                one.pop();
            }
            if (one.peek()!=beak) {
                M++;
                moves.append(oneVal+" " + twoVal+"\n");
            }
            M++;
            moves.append("3 "+oneVal);
            io.println(M);
            if (P>1) {
                io.println(moves);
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