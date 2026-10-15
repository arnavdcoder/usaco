import java.util.*;
import java.io.*;

public class Subset {
    public static void main(String[] args) throws IOException {
        /*
        StringBuilder one = new StringBuilder();
        one.append('0');
        StringBuilder two = new StringBuilder();
        two.append("0");
        System.out.println(one.toString().equals(two.toString()));
        */
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("subset.in"));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        String s = st.nextToken();
        int S = s.length();
        st = new StringTokenizer(br.readLine());
        String t = st.nextToken();
        int T = t.length();
        TreeMap<Integer, Integer> freqs = new TreeMap<>(), freqt = new TreeMap<>();
        for (int i=0;i<18;i++) {
            freqs.put(i, 0);
            freqt.put(i, 0);
        }
        for (int i=0;i<S;i++) {
            int cha = convert(s.charAt(i));
            freqs.put(cha, freqs.get(cha)+1);
        }
        for (int i=0;i<T;i++) {
            int cha = convert(t.charAt(i));
            freqt.put(cha, freqt.get(cha)+1);
        }
        boolean [][] goodPairs = new boolean[18][18];
        for (int i=0;i<18;i++) {
            for (int j=0;j<18;j++) {
                //if (freqs.get(i)==freqt.get(i) && freqs.get(j)==freqt.get(j)) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder tb = new StringBuilder();
                    for (int k=0;k<S;k++) {
                        int chars = convert(s.charAt(k));
                        if (chars==i || chars==j) sb.append(s.charAt(k));
                    }
                    for (int k=0;k<T;k++) {
                        int chart = convert(t.charAt(k));
                        if (chart==i || chart==j) tb.append(t.charAt(k));
                    }
                    goodPairs[i][j] = sb.toString().equals(tb.toString());
                //} else goodPairs[i][j] = false;
            }
        }
        StringBuilder ans = new StringBuilder();
        int Q = Integer.parseInt(br.readLine());
        for (int u=0;u<Q;u++) {
            st = new StringTokenizer(br.readLine());
            TreeSet<Integer> chars = new TreeSet<>();
            String q = st.nextToken();
            for (int i=0;i<q.length();i++) {
                chars.add(convert(q.charAt(i)));
            }
            boolean works = true;
            for (int one : chars) {
                for (int two : chars) {
                    //if (two<=one) continue;
                    works&=goodPairs[one][two];
                }
                if (!works) break;
            }
            ans.append(works ? 'Y' : 'N');
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static int convert(char c) {
        return c-'a';
    }
}