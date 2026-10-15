import java.util.*;
import java.io.*;

public class Seq2 {
    public static List<Integer> solve(long L, int P) {
        List<Integer> sequence = new ArrayList<>();
        if (count(L, P, 0, 0, 1, sequence)) {
            return sequence;
        }
        return new ArrayList<>();
    }
    private static boolean count(long L, int P, int cs, int cx, int start, List<Integer> sequence) {
        if (cs==L && cx==P) {
            return true;
        }
        if (cs>L) {
            return false;
        }
        for (int num=start;num<=L-cs;num++) {
            sequence.add(num);
            if (count(L, P, cs+num, cx^Integer.bitCount(num), num+1, sequence)) {
                return true;
            }
            sequence.remove(sequence.size()-1);
        }
        return false;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long M = Long.parseLong(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            List<Integer> sequence = solve(M, K);
            if (sequence.size()==0) {
                pw.println(-1);
            } else {
                pw.println(sequence.size());
                StringBuilder ans = new StringBuilder();
                ans.append(sequence.get(0));
                for (int i=1;i<sequence.size();i++) {
                    ans.append(" "+sequence.get(i));
                }
                pw.println(ans);
            }
        }    
        pw.close();
        br.close();        
    }
}
