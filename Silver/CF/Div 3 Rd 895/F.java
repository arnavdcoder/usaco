import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st1, st2;
        Node [] n;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            n = new Node[N+1];
            for (int i=1;i<N+1;i++) { //o(n)
                n[i] = new Node(i);
            }
            for (int i=1;i<N+1;i++) { //o(n)
                n[i].goTo = Integer.parseInt(st1.nextToken());
                n[i].cost = Integer.parseInt(st2.nextToken());
                n[n[i].goTo].comeTo.add(i);
            }
            String ans = "";
            for (int head=1;head<=N;head++) {
                if (n[head].processed) continue;
                int curr = head;
                boolean [] visited = new boolean[N+1];
                while (!visited[curr]) { //o(n)
                    visited[curr] = true;
                    curr = n[curr].goTo;
                }
                int start = curr;
                int cycpsrt = curr;
                boolean first = true;
                ArrayList<Integer> processed = new ArrayList<Integer>();
                while (curr!=start || first) { //o(n)
                    if (n[curr].cost<n[cycpsrt].cost) cycpsrt = curr;
                    first = false;
                    curr = n[curr].goTo;
                }
                cycpsrt = n[cycpsrt].goTo; //cycle starting point
                String toAdd = "";
                for (int i=processed.size()-1;i<processed.size();i--) {
                    toAdd+=processed.get(i)+" ";
                }
                curr = cycpsrt;
                first = true;
                while (curr!=cycpsrt || first) {
                    first = false;
                    toAdd+=cycpsrt+" ";
                    n[cycpsrt].processed = true;
                }
                ans+=toAdd;
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
class Node {
    int num;
    int goTo;
    int cost;
    ArrayList<Integer> comeTo;
    boolean processed;
    public Node(int n) {
        this.num = n;
        comeTo = new ArrayList<Integer>();
        processed = false;
    }
}