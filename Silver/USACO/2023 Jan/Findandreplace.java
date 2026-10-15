import java.util.*;
import java.io.*;

public class Findandreplace {
    static Cow [] N = new Cow[52];
    public static void main(String[] args) throws IOException {
        execute();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String sI = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String sF = st.nextToken();
            int ans = 0;
            for (int i=0;i<sF.length();i++) {
                char ci = sI.charAt(i);
                char cf = sF.charAt(i);
                int ici = charToInd(ci);
                int icf = charToInd(cf);
                if (N[ici].cf!='#' && N[ici].cf!=cf) {ans = -1;break;}
                if (ci!=cf && N[ici].cf=='#') ans++;
                N[ici].cf = cf;
                N[icf].comeTo.add(ci);
            }
            int size = 52;
            int cycnt = 0;
            //TreeSet<Character> v = new TreeSet<Character>();
            for (int i=0;i<52;i++) {
                if (N[i].cf=='#') {
                    size--;
                    continue;
                } if (N[i].v) continue;
                TreeSet<Character> visited = new TreeSet<Character>();
                int curr = i;
                boolean cycl = false;
                while (N[curr].cf!='#') {
                    if (visited.contains(N[curr].ci)) {cycl = true;break;}
                    else if (!visited.contains(N[curr].ci) && N[curr].v) break;
                    if (N[curr].ci==N[curr].cf) break;
                    N[curr].v = true;
                    visited.add(N[curr].ci);
                    curr = charToInd(N[curr].cf);
                }
                //pw.println(cycl + " " + N[curr].ci);
                if (cycl) {
                    int og = curr;
                    boolean incnt = true;
                    if (N[curr].comeTo.size()>1) {incnt = false; break;}
                    curr = charToInd(N[curr].cf);
                    while (curr!=og) {
                        if (N[curr].comeTo.size()>1) {incnt = false; break;}
                        curr = charToInd(N[curr].cf);
                    }
                    if (incnt) cycnt++;
                    //cycnt++;
                }
            }
            if (cycnt>0 && size>51) ans = -1;
            if (ans!=-1) ans+=cycnt;
            //pw.println(cycnt);
            pw.println(ans);
            reset();
        }
        pw.close();
        br.close();
    }
    public static int charToInd(char c) {
        if (c=='#') return -1;
        else if ((int)c<96) return (int)c-65;
        else if ((int)c>96) return (int)c-97+26;
        else return -1;
    }
    public static void execute() {
        for (int i=0;i<26;i++) {
            N[i] = new Cow((char)(i+65));
        }
        for (int i=26;i<52;i++) {
            N[i] = new Cow((char)(i+97-26));
        }
    }
    public static void reset() {
        for (int i=0;i<52;i++) {
            N[i].cf = '#'; //35
            N[i].v = false;
            N[i].comeTo.clear();
        }
    }
}
class Cow {
    char ci;
    char cf;
    HashSet<Character> comeTo;
    boolean v;
    public Cow(char i) {
        ci = i;
        cf = '#';
        v = false;
        comeTo = new HashSet<Character>();
    }
    public boolean equals(Cow o) {
        return ci==o.ci;
    }
}