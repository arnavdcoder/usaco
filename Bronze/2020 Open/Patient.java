import java.util.*;
import java.io.*;

public class Patient {
    public static void main(String[] Args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("tracing.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("tracing.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());
        int [] Inf = new int [N];
        Hsh [] Gol = new Hsh[T];
        st = new StringTokenizer(br.readLine());
        String str = st.nextToken();
        for (int i=0;i<N;i++) {
            Inf[i] = str.charAt(i) - '0';
        } 
        for (int i=0;i<T;i++) {
            st = new StringTokenizer(br.readLine());
            Gol[i] = new Hsh(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
        br.close();
        Arrays.sort(Gol, new Sortt());
        //for (Hsh h : Gol) {pw.println(h.time);}
        int [] Current;
        HashSet<Integer> Ps = new HashSet<Integer>();
        boolean allEq;
        int [] Handshakes;
        int Kmin = Integer.MAX_VALUE;int Kmax = 0;
        for (int pz=0;pz<N;pz++) {
            int lowK = Integer.MAX_VALUE;int highK = 0;
            for (int pk = 0;pk<=T;pk++) {
                Handshakes = new int [N];
                Arrays.fill(Handshakes, 0);
                Current = new int [N];
                Arrays.fill(Current, 0);
                Current[pz] = 1;
                for (int le=0;le<T;le++) {
                    if (Current[Gol[le].C1-1]==1 && Handshakes[Gol[le].C1-1]<pk) {
                        Handshakes[Gol[le].C1-1]++;
                        Current[Gol[le].C2-1]=1;
                    } else if (Current[Gol[le].C2-1]==1 && Handshakes[Gol[le].C2-1]<pk) {
                        Handshakes[Gol[le].C2-1]++;
                        Current[Gol[le].C1-1]=1;
                    }
                }
                allEq = true;
                if (pk==4 && Ps.contains(pz)) {for (int a : Current) {System.out.println(a);}}
                for (int k=0;k<N;k++) {
                    if (Inf[k]!=Current[k]) {allEq = false;break;}
                }
                if (allEq) {Ps.add(pz);lowK=Math.min(lowK, pk);highK = Math.max(highK, pk);}
            } 
            Kmin = Math.min(lowK, Kmin);
            Kmax = Math.max(Kmax, highK);
            //System.out.println(Kmax);
        }
        for(int element : Ps) {System.out.println(element);}
        if (Kmax==T) {pw.println(Ps.size() + " " + Kmin + " Infinity");}
        else {pw.println(Ps.size() + " " + Kmin + " " + Kmax);}
        pw.close();
    }
    static class Sortt implements Comparator<Hsh> {
        public int compare(Hsh s1, Hsh s2) {return Integer.compare(s1.time, s2.time);}
    }
}
final class Hsh {
    int time;
    int C1;
    int C2;
    public Hsh(int _T, int _C1, int _C2) {
        this.time = _T;
        this.C1 = _C1;
        this.C2 = _C2;
    }
}