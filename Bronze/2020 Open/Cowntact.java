import java.util.*;
import java.io.*;

public class Cowntact {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());
        Cow [] Inf = new Cow[N];
        Shake [] Log = new Shake[T];
        st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        for (int i=0;i<N;i++) {
            Inf[i] = new Cow();
            Inf[i].inf = S.charAt(i) - '0';
        }
        for (int i=0;i<T;i++) {
            st = new StringTokenizer(br.readLine());
            Log[i] = new Shake(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())-1, Integer.parseInt(st.nextToken())-1);
        }
        br.close();
        Arrays.sort(Log, new Tsort());
        //for (Shake sh : Log) {System.out.println(sh.t + " " + sh.c1 + " " + sh.c2);}
        Cow [] Curr;
        int Kmax = 0; int Kmin = Integer.MAX_VALUE;
        HashSet<Integer> PZs = new HashSet<Integer>();
        for (int i=0;i<N;i++) {
            int highK = 0; int lowK = Integer.MAX_VALUE;
            for (int pk = 0;pk<=T;pk++) {
                Curr = new Cow [N];
                Arrays.fill(Curr, new Cow(0, 0));
                Curr[i].inf = 1;
                //System.out.println(i + " " + pk);
                for (int j=0;j<T;j++) {
                    if (Curr[Log[j].c1].inf==1 && Curr[Log[j].c1].NS<pk) {
                        Curr[Log[j].c1].NS++;
                        Curr[Log[j].c2].inf = 1;
                        System.out.println();
                    } else if (Curr[Log[j].c2].inf==1 && Curr[Log[j].c2].NS<pk) {
                        
                        Curr[Log[j].c2].NS++;
                        Curr[Log[j].c1].inf = 1;
                        //System.out.println("hi");
                    }
                    boolean alleq = true;
                    for (int k=0;k<N;k++) {
                        System.out.print(Curr[k].inf + " ");
                        if (Curr[k].inf!=Inf[k].inf) {alleq = false;break;}
                        
                    }
                    System.out.println();
                    if (alleq) {lowK = Math.min(lowK, pk);highK = Math.max(highK, pk);PZs.add(i);}
                }
            }
            Kmax = Math.max(Kmax, highK);
            Kmin = Math.min(Kmin, lowK);
        }
        pw.println(PZs.size() + " " + Kmin + " " + Kmax);
        pw.close();
    }
    static class Tsort implements Comparator<Shake> {
        public int compare(Shake s1, Shake s2) {return Integer.compare(s1.t, s2.t);}
    }
}
final class Cow {
    int inf;
    int NS;
    public Cow() {
        this.inf = 0;
        this.NS = 0;
    }
    public Cow(int _inf, int _NS) {
        this.inf = _inf;
        this.NS = _NS;
    }
}
final class Shake {
    int t;
    int c1;
    int c2;
    public Shake(int _t, int _c1, int _c2) {
        this.t = _t;
        this.c1 = _c1;
        this.c2 = _c2;
    }
}