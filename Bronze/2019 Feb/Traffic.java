import java.util.*;
import java.io.*;

public class Traffic {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("traffic.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("traffic.out"));
        int N = Integer.parseInt(br.readLine());
        S [] Ss = new S[N];
        ArrayList<String> Types = new ArrayList<String>();
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            Ss[i] = new S(st.nextToken(), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
            Types.add(Ss[i].type);
        }
        br.close();
        int startInd = Types.indexOf("none");
        int currmin = Ss[startInd].min;
        int currmax = Ss[startInd].max;
        for (int i=startInd+1;i<N;i++) {
            if (Types.get(i).equals("none")) {
                currmin = Math.max(currmin, Ss[i].min);
                currmax = Math.min(currmax, Ss[i].max);
            } else if (Types.get(i).equals("on")) {
                currmin+=Ss[i].min;
                currmax+=Ss[i].max;
            } else {
                currmin-=Ss[i].max;
                currmax-=Ss[i].min;
            }
        }
        int endmin = currmin; int endmax = currmax;
        currmin = Ss[startInd].min;
        currmax = Ss[startInd].max;
        int a = startInd+1;
        //System.out.println(Types.get(a));
        while (a<N && Types.get(a).equals("none")) {
            currmin = Math.max(currmin, Ss[a].min);
            currmax = Math.min(currmax, Ss[a].max);
            a++;
        }
        
        for (int i=startInd-1;i>=0;i--) {
            if (Types.get(i).equals("on")) {
                currmin-=Ss[i].max;
                currmax-=Ss[i].min;
            } else {
                currmin+=Ss[i].min;
                currmax+=Ss[i].max;
            }
        }
        if (currmin < 0) {currmin = 0;}
        if (currmax < 0) {currmax = 0;}
        if (endmin < 0) {endmin = 0;}
        if (endmax < 0) {endmax = 0;}
        pw.println(currmin + " " + currmax);
        pw.println(endmin + " " + endmax);
        pw.close();
    }
}
final class S {
    String type;
    int min;
    int max;
    public S(String _type, int _min, int _max) {
        this.type = _type;
        this.min = _min;
        this.max = _max;
    }
}