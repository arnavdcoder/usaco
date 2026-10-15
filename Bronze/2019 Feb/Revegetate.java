import java.util.*;
import java.io.*;

public class Revegetate {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("revegetate.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("revegetate.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Pasture [] Ps = new Pasture[N];
        for (int i=0;i<N;i++) {
            Ps[i] = new Pasture(i+1);
        }
        int [][] nonSames = new int[M][2];
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0;j<2;j++) {
                nonSames[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        br.close();
        ArrayList<Integer> Answers = new ArrayList<Integer>();
        for (int i=0;i<N;i++) {
            TreeSet<Integer> PVals = new TreeSet<Integer>();
            PVals.add(1);PVals.add(2);PVals.add(3);PVals.add(4);
            for (int j=0;j<M;j++) {
                int a = nonSames[j][0];
                int b = nonSames[j][1];
                if (a==i+1) {
                    if (b<a) {
                        if (PVals.contains(Ps[b-1].grass)) {
                            PVals.remove(Ps[b-1].grass);
                        }
                    }
                } else if (b==i+1) {
                    if (a<b) {
                        if (PVals.contains(Ps[a-1].grass)) {
                            PVals.remove(Ps[a-1].grass);
                        }
                    }
                }
            }
            Answers.add(PVals.first());
            Ps[i].grass = PVals.first();
        }
        for (int element : Answers) {
            pw.print(element);
        }
        pw.close();
    }
}
final class Pasture {
    int num;
    int grass;
    public Pasture(int _num) {
        this.num = _num;
    }
}