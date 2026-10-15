import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        //Character [] Letters = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String toAdd = st.nextToken();
            int ans = S.length();
            for (int i=0;i<toAdd.length();i++) {
                if (S.indexOf(toAdd.charAt(i))!=-1) {
                    for (int j=0;j<i;j++) {
                        if (S.indexOf(toAdd.charAt(j))<)
                    }
                } else {ans++;
            }
        }
        pw.close();
        br.close();
    }
    public static void set(TreeMap<Character, Integer> Letters) {
        Letters.put('a', 0);
        Letters.put('b', 0);
        Letters.put('c', 0);
        Letters.put('d', 0);
        Letters.put('e', 0);
        Letters.put('f', 0);
        Letters.put('g', 0);
        Letters.put('h', 0);
        Letters.put('i', 0);
        Letters.put('j', 0);
        Letters.put('k', 0);
        Letters.put('l', 0);
        Letters.put('m', 0);
        Letters.put('n', 0);
        Letters.put('o', 0);
        Letters.put('p', 0);
        Letters.put('q', 0);
        Letters.put('r', 0);
        Letters.put('s', 0);
        Letters.put('t', 0);
        Letters.put('u', 0);
        Letters.put('v', 0);
        Letters.put('w', 0);
        Letters.put('x', 0);
        Letters.put('y', 0);
        Letters.put('z', 0);
    }
}