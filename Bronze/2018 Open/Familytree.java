import java.util.*;
import java.lang.*;
import java.io.*;

public class Familytree {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("family.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("family.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        String A = st.nextToken();
        String B = st.nextToken();
        HashMap<String, Cow> map = new HashMap<String, Cow>();
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String Mom = st.nextToken(), Kid = st.nextToken();
            if (!map.containsKey(Mom)) {
                map.put(Mom, new Cow(Mom));
            }
            map.get(Mom).Children.add(Kid);
            if (!map.containsKey(Kid)) {
                map.put(Kid, new Cow(Kid));
            }
            map.get(Kid).Mother = Mom;
        }
        br.close();
        String S = searchMom(map, A, B);
        if (S.equals("NOTFOUND")) {
            S = searchMom(map, B, A);
        } if (S.equals("NOTFOUND")) {
            boolean foundAnc = false;
            Cow curCow = map.get(A);
            while (!curCow.Mother.equals("")) {
                curCow.visited = true;
                curCow = map.get(curCow.Mother);
            }
            curCow.visited = true;
            curCow = map.get(B);
            while (!curCow.Mother.equals("")) {
                if (curCow.visited == true) {foundAnc = true;break;}
                curCow = map.get(curCow.Mother);
            } 
            if (foundAnc) {S = "COUSINS";}
            else {S = "NOT RELATED";}
        }
        pw.println(S);
        pw.close();
    }
    public static String searchMom(HashMap<String, Cow> Hmap, String kid, String wanted) {
        Cow currCow = Hmap.get(kid);
        boolean foundRel = false;
        String ans = "";
        int Number = 0;String str = "";
        while (!currCow.Mother.equals("")) {
            Number++;
            if (currCow.Mother.equals(wanted)) {
                str = "mom";foundRel = true;break;
            }
            Number--;
            currCow = Hmap.get(currCow.Mother);
            if (currCow.Children.contains(wanted)) {
                str = "aunt";foundRel = true;break;
            }
            Number++;
        }
        if (foundRel) {
            if (str.equals("mom")) {
                for (int i=0;i<Number-2;i++) {ans+="great-";}
                if (Number>1) {ans+="grand-";}
                ans+="mother";
            } else {
                if (Number==0) {ans="SIBLINGS";return ans;}
                else {
                    for (int i=0;i<Number-1;i++) {
                        ans+="great-";
                    }
                    ans+="aunt";
                }
            }
            return wanted + " is the " + ans + " of " + kid;
        } else {return "NOTFOUND";}
    }
}
final class Cow {
    String Name;
    String Mother;
    ArrayList<String> Children;
    boolean visited;
    public Cow(String _name) {
        this.Name = _name;
        this.Mother = "";
        this.Children = new ArrayList<String>();
        this.visited = false;
    }
}