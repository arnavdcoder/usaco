import java.util.*;
import java.io.*;

public class E2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            String one = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String two = st.nextToken();
            Node[] n = new Node[N];
            TreeMap<Character, TreeSet<Integer>> map = new TreeMap<>();
            for (int i=0;i<N;i++) {
                if (!map.containsKey(one.charAt(i))) {
                    map.put(one.charAt(i), new TreeSet<Integer>());
                }
                map.get(one.charAt(i)).add(i);
                n[i] = new Node(i);
                n[i].c = one.charAt(i);
            }
            Queue<Integer> bfs = new LinkedList<>();
            int cc = 0;
            for (int i=0;i<N;i++) {
                if(n[i].v) continue;
                cc++;
                bfs.add(i);
                n[i].v = true;
                while (bfs.size()>0) {
                    int x = bfs.poll();
                    n[x].cc = cc;
                    if (x-K>=0 && !n[x-K].v) {
                        bfs.add(x-K);
                        n[x-K].v = true;
                    }
                    if (x-K-1>=0 && !n[x-K-1].v) {
                        bfs.add(x-K-1);
                        n[x-K-1].v = true;
                    }
                    if (x+K<N && !n[x+K].v) {
                        bfs.add(x+K);
                        n[x+K].v = true;
                    }
                    if (x+K+1<N && !n[x+K+1].v) {
                        bfs.add(x+K+1);
                        n[x+K+1].v = true;
                    }
                }
            }
            boolean pos = true;
            for (int i=0;i<N;i++) {
                char want = two.charAt(i);
                //TreeSet<Integer> pos = map.get(want);
                int rem = -1;
                if (map.containsKey(want)) {
                    for (int x : map.get(want)) {
                        if (n[x].cc==n[i].cc) {
                            rem = x;
                            break;
                        }
                    }
                }
                if (rem==-1) {
                    pos = false;
                    break;
                }
                map.get(want).remove(rem);
            }
            if (pos) {
                pw.println("yes");
            } else {
                pw.println("no");
            }
        }
        pw.close();
        br.close();
    }
    static class Node {
        char c;
        int ind;
        boolean v;
        int cc;
        public Node(int i) {
            ind = i;
            v = false;
            cc = -1;
        }
    }
}
