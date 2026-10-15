import java.util.*;
import java.io.*;

public class Connect {
    public static void reset(ArrayList<Node> N) {for (Node O : N) {O.visited=false;}}
    public static TreeSet<Integer> DFS(ArrayList<Node> N, int start) {
        TreeSet<Integer> toReturn = new TreeSet<Integer>();
        Stack<Integer> dfs = new Stack<Integer>();
        dfs.push(start);
        while (dfs.size()>0) {
            int x = dfs.pop();
            toReturn.add(x);
            N.get(x).visited = true;
            for (int n : N.get(x).Adj) {
                if (!N.get(n).visited) {dfs.push(n);}
            }
        }
        return toReturn;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("Connect.in"));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        ArrayList<TreeSet<Integer>> Trees = new ArrayList<TreeSet<Integer>>();;
        StringTokenizer st;
        int N, M, a, b, ZFi, NFi, mDTO, mDTN;
        long ans1, ans2;
        ArrayList<Node> Nodes = new ArrayList<Node>();
        TreeSet<Integer> Test;
        for (int u=0;u<T;u++) {
            //Graph Creation
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            Nodes.clear();
            Trees.clear();
            for (int i=0;i<N;i++) {
                Nodes.add(new Node(i));
            }
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                a = Integer.parseInt(st.nextToken())-1;
                b = Integer.parseInt(st.nextToken())-1;
                Nodes.get(a).Adj.add(b);
                Nodes.get(b).Adj.add(a);
            }
            //Check if they are all already Connected
            Test = DFS(Nodes, 0);
            if (Test.contains(N-1)) {
                pw.println(0);
            } else {
                //Create Tree
                reset(Nodes);
                NFi = 0;ZFi = 0;
                for (int i=0;i<N;i++) {
                    if (!Nodes.get(i).visited) {
                        Trees.add(DFS(Nodes, i));
                        if (Trees.get(Trees.size()-1).contains(0)) {ZFi=Trees.size()-1;}
                        if (Trees.get(Trees.size()-1).contains(N-1)) {NFi=Trees.size()-1;}
                    }
                }
                //Search for 1 Path
                ans1 = Long.MAX_VALUE;
                //for (TreeSet<Integer> Set : Trees) {System.out.print(Set + " || ");}
                //System.out.println();
                //Trees.get(NFi).add(0);
                for (int x : Trees.get(ZFi)) {
                    //System.out.println(x);
                    if (Trees.get(NFi).floor(x)==null) {ans1 = (long)Math.min(ans1, Trees.get(NFi).ceiling(x)-x);}
                    else {ans1 = (long) Math.min(ans1, Math.min(Trees.get(NFi).ceiling(x)-x, x-Trees.get(NFi).floor(x)));}
                }
                //Trees.get(NFi).remove(0);
                //pw.println(ans1);
                ans1 = (long) (Math.pow(Math.floor((double)ans1/2), 2) + Math.pow(Math.ceil((double)ans1/2), 2));
                //pw.println(ans1);
                //Search for 2 Paths
                ans2 = Long.MAX_VALUE;
                for (int i=0;i<Trees.size();i++) {
                    if (i==ZFi || i==NFi || Trees.get(i).size()==1) {continue;}
                    mDTO = Integer.MAX_VALUE;
                    mDTN = Integer.MAX_VALUE;
                    for (int e : Trees.get(i)) {
                        //Zero
                        if (Trees.get(ZFi).ceiling(e)==null) {
                            mDTO = Math.min(mDTO, e-Trees.get(ZFi).floor(e));
                        }
                        else {
                            mDTO = Math.min(mDTO, Math.min(Trees.get(ZFi).ceiling(e)-e, e-Trees.get(ZFi).floor(e)));
                        }
                        //N
                        if (Trees.get(NFi).floor(e)==null) {
                            mDTN = Math.min(mDTN, Trees.get(NFi).ceiling(e)-e);
                        }
                        else {
                            mDTN = Math.min(mDTN, Math.min(Trees.get(NFi).ceiling(e)-e, e-Trees.get(NFi).floor(e)));
                        }
                    }
                    ans2 = (long)Math.min(ans2, (long)(Math.pow(mDTO, 2) + Math.pow(mDTN, 2)));
                }
                //pw.println(ans2);
                pw.println(Math.min(ans1, ans2));
            }
        }    
        pw.close();
        br.close();            
    }
}
final class Node {
    int val;
    ArrayList<Integer> Adj;
    boolean visited;
    public Node(int u) {
        this.val = u;
        this.Adj = new ArrayList<Integer>();
        this.visited = false;
    }
}