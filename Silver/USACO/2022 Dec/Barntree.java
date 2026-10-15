import java.util.*;
import java.io.*;

public class Barntree {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Node [] Ns = new Node[N+1];
        long tot = 0;
        for (int i=1;i<N+1;i++) {
            Ns[i] = new Node(i);
            Ns[i].val = Long.parseLong(st.nextToken());
            tot += Ns[i].val;
        }
        long each = tot/N;
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int one = Integer.parseInt(st.nextToken());
            int two = Integer.parseInt(st.nextToken());
            Ns[one].Child.add(two);
            Ns[two].Child.add(one);
        }
        Queue<Integer> Q = new LinkedList<Integer>();
        Q.add(1);
        boolean [] v = new boolean[N+1];
        v[1] = true;
        Ns[1].parent = 0;
        HashSet<Integer> Leaves = new HashSet<Integer>();
        while (Q.size()>0) {
            int y = Q.poll();
            Node curr = Ns[y];
            HashSet<Integer> toRemove = new HashSet<Integer>();
            boolean leaf = true;
            for (int x : curr.Child) {
                if (v[x]) {toRemove.add(x);continue;}
                leaf = false;
                Q.add(x);
                v[x]=true;
                Ns[x].parent = y;
            }
            if (leaf) Leaves.add(y);
            curr.Child.removeAll(toRemove);
        }
        Q.clear();
        v = new boolean[N+1];
        for (int x : Leaves) {Q.add(x);v[x] = true;}
        ArrayList<Order> Up = new ArrayList<Order>();
        ArrayList<Order> Down = new ArrayList<Order>();
        while (Q.size()>0) {
            int y = Q.poll();
            Node curr = Ns[y];
            long non = curr.val - each;
            if (y!=1) {
                Ns[curr.parent].val+=non;
                if (non>0) {
                    Up.add(new Order(y, curr.parent, non));
                } else if (non<0) {
                    Down.add(new Order(curr.parent, y, -non));
                }
                if (!v[curr.parent]) {
                    boolean acv = true;
                    for (int x : Ns[curr.parent].Child) {
                        if (!v[x]) {
                            acv = false;break;
                        }
                    }
                    if (acv) {
                        v[curr.parent] = true;
                        Q.add(curr.parent);
                    }     
                }
            }
        }
        int ans = Up.size()+Down.size();
        pw.println(ans);
        for (int i=0;i<Up.size();i++) {
            pw.println(Up.get(i).toString());
        }
        for (int i=Down.size()-1;i>=0;i--) {
            pw.println(Down.get(i).toString());
        }
        pw.close();
        br.close();
    }
}
class Node {
    int num;
    long val;
    ArrayList<Integer> Child;
    int parent;
    public Node(int n) {
        num = n;
        Child = new ArrayList<Integer>();
    }
}
class Order {
    int dep;
    int arr;
    long num;
    public Order(int d, int a, long n) {
        dep = d;
        arr = a;
        num = n;
    }
    public String toString() {
        return dep + " " + arr + " " + num;
    }
}