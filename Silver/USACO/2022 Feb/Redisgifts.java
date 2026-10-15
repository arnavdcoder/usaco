import java.util.*;
import java.io.*;

public class Redisgifts {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        ArrayList<Cow> Cs = new ArrayList<Cow>();
        for (int i=0;i<N;i++) {
            Cs.add(new Cow(i+1));
        }
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0;j<N;j++) {
                Cs.get(i).Pref.add(Integer.parseInt(st.nextToken()));
            }
        }
        for (Cow Curr : Cs) {
            for (Cow C : Cs) {
                if (C.val==Curr.val) continue;
                if (C.Pref.indexOf(Curr.val)<C.Pref.indexOf(C.val)) {   
                    Curr.Adj.add(C.val);
                }
            }
        }
        Stack<Integer> q = new Stack<>();
        int bG;
        for (int i=0;i<Cs.size();i++) {
            Cow Curr = Cs.get(i);
            bG = Curr.val;
            q.clear();
            q.push(Curr.val);
            while (q.size()>0) {
                Cow C = Cs.get(q.pop()-1);
                C.visited = true;
                if (Curr.Pref.indexOf(C.val)<Curr.Pref.indexOf(bG)) bG = C.val;
                for (int x : C.Adj) {
                    if (!Cs.get(x-1).visited) q.add(x);
                }
            }
            for (Cow X : Cs) {X.visited = false;}
            pw.println(bG);
        }
        pw.close();
        br.close();
    }
}
final class Cow {
    ArrayList<Integer> Pref;
    ArrayList<Integer> Adj;
    int val;
    boolean visited;
    public Cow(int _val) {
        this.val = _val;
        this.visited = false;
        this.Adj = new ArrayList<Integer>();
        this.Pref = new ArrayList<Integer>();
    }
}