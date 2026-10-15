import java.util.*;
import java.io.*;

public class P901 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int type = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        long [] vals = new long[5];
        int ind = 0;
        while (ind<S.length()) {
            char sign = S.charAt(ind);
            ind++;
            String coef = "";
            while (ind<S.length() && isDigit(S.charAt(ind))) {
                coef+=S.charAt(ind);
                if (ind==S.length()) break;
                ind++;
            }
            if (coef.equals("")) coef = "1";
            if (ind>=S.length()) vals[4]+= sign=='+' ? Integer.parseInt(coef) : -Integer.parseInt(coef);
            else vals[map(S.charAt(ind))] += sign=='+' ? Integer.parseInt(coef) : -Integer.parseInt(coef);
            if (ind<S.length() && map(S.charAt(ind))<4) ind++;
        }
        if (type==1) {
            pw.println(vals[0]+vals[1]+vals[2]+vals[3]+vals[4]);
            pw.close();
            return;
        }
        st = new StringTokenizer(br.readLine());
        br.close();
        int lo = Integer.parseInt(st.nextToken());
        int hi = Integer.parseInt(st.nextToken());
        long res = Long.parseLong(st.nextToken());
        res-=vals[4];
        TreeMap<Long, Integer> axby = new TreeMap<>();
        TreeMap<Long, Integer> czdt = new TreeMap<>();
        for (int i=lo;i<=hi;i++) {
            for (int j=lo;j<=hi;j++) {
                long axbyval = vals[0]*i+vals[1]*j;
                if (!axby.containsKey(axbyval)) axby.put(axbyval, 0);
                axby.put(axbyval, axby.get(axbyval)+1);
                long czdtval = vals[2]*i+vals[3]*j;
                if (!czdt.containsKey(czdtval)) czdt.put(czdtval, 0);
                czdt.put(czdtval, czdt.get(czdtval)+1);
            }
        }
        int ans = 0;
        ArrayList<Long> czdtvs;
        czdtvs = new ArrayList<>();
        for (long key : czdt.keySet()) czdtvs.add(key);
        for (long key : axby.keySet()) {
            if (Collections.binarySearch(czdtvs, res-key)>=0) {
                ans+=axby.get(key)*czdt.get(res-key);
            }
        }
        pw.println(ans);
        pw.close();
    }
    public static boolean isDigit(char c) {
        if (c<=57 && c>=48) return true;
        return false;
    }
    public static boolean isLetter(char c) {
        return c=='x' || c=='y' || c=='z' || c=='t';
    }
    public static int map(char c) {
        if (c=='x') return 0;
        if (c=='y') return 1;
        if (c=='z') return 2;
        if (c=='t') return 3;
        return 4;
    }
}