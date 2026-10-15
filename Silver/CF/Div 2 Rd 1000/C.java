import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw =new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Node [] a = new Node[N];
            for (int i=0;i<N;i++) {
                a[i] = new Node(i);
            }
            int ans = 0;
            int max = 0;
            for (int i=0;i<N-1;i++) {
                st = new StringTokenizer(br.readLine());
                int one = Integer.parseInt(st.nextToken())-1;
                int two = Integer.parseInt(st.nextToken())-1;
                a[one].adj.add(two);
                a[two].adj.add(one);
            }
            for (Node x : a) {
                if (x.adj.size()==1) {
                    a[x.adj.first()].out1++;
                }
            }
            for (int i=0;i<N;i++) {
                if (a[i].adj.size()>a[max].adj.size()) {max = i;}
                else if (a[i].adj.size()==a[max].adj.size()) {
                    if (a[i].out1>a[max].out1) max = i;
                }
            }
            if (N==2 || N==3) {
                pw.println(N-2);
                continue;
            }
            ans+=a[max].adj.size();
            for (int x : a[max].adj) {
                a[x].adj.remove(max);
            }
            a[max].adj.clear();
            int ogmax = max;
            max = ogmax==0 ? 1 : 0;
            for (int i=0;i<N;i++) {
                if (i==ogmax) continue;
                if (a[i].adj.size()>a[max].adj.size()) {max = i;}
            }
            ans+=a[max].adj.size()-1;
            pw.println(ans);
        }
        pw.close();
    }
    static class Node {
        int num;
        TreeSet<Integer> adj;
        int out1;
        public Node(int i) {
            num = i;
            adj = new TreeSet<>();
            out1 = 0;
        }
    }
}