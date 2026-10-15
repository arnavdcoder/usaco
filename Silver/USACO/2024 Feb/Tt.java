import java.util.*;
import java.io.*;

public class Tt {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int T = io.intl();
        Deq<Integer> one, two;
        for (int u=0;u<T;u++) {
            one = new Deq<>();
            two = new Deq<>();
            int N = io.newLine().nextInt();
            int P = io.nextInt();
            String S1 = io.newLine().next();
            String S2 = io.newLine().next();
            one.push_back(S1.charAt(0)-'0');
            two.push_back(S2.charAt(0)-'0');
            for (int i=1;i<N;i++) {
                if (S1.charAt(i)!=S1.charAt(i-1)) 
                    one.push_back(S1.charAt(i)-'0');
                if (S2.charAt(i)!=S2.charAt(i-1)) 
                    two.push_back(S2.charAt(i)-'0');
            }
            int mooves = 0;
            if (one.peek_front()!=two.peek_front() && one.size()+two.size()<=3) mooves = one.size()+two.size()-2;
            else if (one.peek_front()!=two.peek_front()) {
                mooves = one.size()+two.size()-1;
            } else {
                mooves = one.size()+two.size();
            }
            io.println(mooves);
            if (P==1 || mooves==0) continue;
            if (one.peek_front()==two.peek_front()) {
                if (one.peek_front()==1) two.push_front(2);
                else two.push_front(1);
            }
            StringBuilder moves = new StringBuilder();
            if (one.peek_back()==two.peek_back()) {
                if (one.size()>1) {
                    one.pop_back();
                    moves.append("1 2\n");
                } else {
                    two.pop_back();
                    moves.append("2 1\n");
                }
            }
            if (one.size()==two.size() && one.size()==1) {
                io.print(moves);
                continue;
            }
            int b = 0;
            if (one.size()>1) {
                b = one.pop_back();
                moves.append("1 3\n");
            } else {
                b = two.pop_back();
                moves.append("2 3\n");
            }
            Deq<Integer> tube;
            String tubeNum = "2";
            String not = "1";
            if (one.peek_front()==b) {
                tube = two;
            }
            else {
                tube = one;
                tubeNum = "1";
                not = "2";
            }
            while (tube.size()>1) {
                int top = tube.pop_back();
                if (top==b) moves.append(tubeNum+" 3\n");
                else moves.append(tubeNum+" "+not+"\n");
            }
            tubeNum = "1";
            not = "2";
            if (one.peek_front()==b) tube = one;
            else {
                tube = two;
                tubeNum = "2";
                not = "1";
            }
            while (tube.size()>1) {
                int top = tube.pop_back();
                if (top==b) moves.append(tubeNum+" 3\n");
                else moves.append(tubeNum+" "+not+"\n");
            }
            if (one.peek_front()==b) moves.append("3 1");
            else moves.append("3 2");
            io.println(moves);
        }
        io.printAll();
        io.closein();
    }
}
class Deq<T> extends ArrayDeque<T> {
    public void push_back(T e) {
        this.addLast(e);
    }
    public void push_front(T e) {
        this.addFirst(e);
    }
    public T pop_back() {
        return this.removeLast();
    }
    public T pop_front() {
        return this.removeFirst();
    }
    public T peek_back() {
        return this.peekLast();
    }
    public T peek_front() {
        return this.peekFirst();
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