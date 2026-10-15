import java.util.*;
import java.io.*;

public class Fr {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            Node [] n = new Node[52];
            String beg = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String end = st.nextToken();
            TreeSet<Integer> unused = new TreeSet<>();
            for (int i=0;i<52;i++) {
                n[i] = new Node(i);
                unused.add(i);
            }
            long ans = 0;
            boolean pos = true;
            for (int i=0;i<beg.length();i++) {
                char one = beg.charAt(i);
                char two = end.charAt(i);
                unused.remove(Node.lets.indexOf(one));
                n[Node.lets.indexOf(one)].out.add(Node.lets.indexOf(two));
                n[Node.lets.indexOf(two)].in.add(Node.lets.indexOf(one));
                if (one!=two) ans++;
                if (n[Node.lets.indexOf(one)].out.size()>1) pos = false;
            }
            if (unused.size()==0 && !beg.equals(end)) pos = false;
            if (!pos) pw.println(-1);
            if (!pos) continue;
            for (int i=0;i<52;i++) {
                if (n[i].v) continue;
                n[i].v = true;
                if (n[i].out.size()==0 || n[i].out.first()==i) continue;
                boolean isLoop = true;
                Deque<Integer> s = new ArrayDeque<>();
                s.push(i);
                while (s.size()>0) {
                    int curr = s.pop();
                    if (n[curr].in.size()>1) {
                        isLoop = false;
                        break;
                    }
                    if (n[curr].out.size()==0) continue;
                    int next = n[curr].out.first();
                    if (!n[next].v) s.push(next);
                    else if (next==i) break;
                    n[next].v = true;
                }
                if (isLoop) ans++;
            }
            pw.println(ans);
        }
        pw.close();
    }
    static class Node {
        static String lets = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        char c;
        TreeSet<Integer> out, in;
        int ind;
        boolean v;
        public Node(int x) {
            c = lets.charAt(x);
            ind = x;
            out = new TreeSet<>();
            in = new TreeSet<>();
            v = false;
        }
    }
}