import java.util.*;
import java.io.*;

public class Evolution {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("evolution.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("evolution.out"));
        int N = Integer.parseInt(br.readLine());
        Cow [] Cows = new Cow[N];
        HashSet<String> Chars = new HashSet<String>();
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int numprops = Integer.parseInt(st.nextToken());
            Cows[i] = new Cow(numprops);
            for (int j=0;j<numprops;j++) {
                Cows[i].Space.add(st.nextToken());
                Chars.add(Cows[i].Space.get(j));
            }
        }
        br.close();
        String ans = "yes";
        for (String c1 : Chars) {
            for (String c2 : Chars) {
                if (c1.equals(c2)) {continue;}
                boolean c1b = false, c2b = false, together = false;
                for (Cow C : Cows) {
                    if (C.Space.contains(c1) && C.Space.contains(c2)) {
                        together = true;
                    } else if (C.Space.contains(c1)) {
                        c1b = true;
                    } else if (C.Space.contains(c2)) {
                        c2b = true;
                    }
                }
                if (c1b && c2b && together) {
                    ans = "no";
                }
            }
        }
        pw.println(ans);
        pw.close();
    }
}
class Cow {
    int numprops;
    ArrayList<String> Space;
    public Cow(int _numps) {
        this.numprops = _numps;
        Space = new ArrayList<String>();
    }
}