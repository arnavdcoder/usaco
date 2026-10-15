import java.util.*;
import java.io.*;

public class Test {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        char [] C;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            C = new char[S.length()];
            for (int i=0;i<S.length();i++) {
                C[i] = S.charAt(i);
            }
            boolean printed = false;
            for (int i=0;i<C.length;i++) {
                if (i<C.length-1 && C[i]==C[i+1]) {
                    String toPrint = String.valueOf(C[i]) + C[i+1];
                    pw.println(toPrint);printed=true;break;
                } if (i<C.length-3) {
                    String toPrint = String.valueOf(C[i]) + C[i+1] + C[i+2] + C[i+3];
                    HashSet<Character> cs = new HashSet<Character>();
                    cs.add(C[i]);cs.add(C[i+1]);cs.add(C[i+2]);cs.add(C[i+3]);
                    if (cs.size()==2 && !(C[i]==C[i+2] && C[i+1]==C[i+3])) {
                        pw.println(toPrint);printed=true;break;
                    } else if (cs.size()==4) {
                        pw.println(toPrint);printed=true;break;
                    }
                } if (i<C.length-4) {
                    String toPrint = String.valueOf(C[i]) + C[i+1] + C[i+2] + C[i+3]+C[i+4];
                    HashSet<Character> cs = new HashSet<Character>();
                    cs.add(C[i]);cs.add(C[i+1]);cs.add(C[i+2]);cs.add(C[i+3]);cs.add(C[i+4]);
                    if (cs.size()==4) {
                        pw.println(toPrint);printed=true;break;
                    }
                }
            }
            if (!printed) pw.println(-1);
        }
        pw.close();
        br.close();
    }
}