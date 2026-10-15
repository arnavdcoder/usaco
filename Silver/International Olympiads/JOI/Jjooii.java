import java.util.*;
import java.io.*;

public class Jjooii {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        TreeSet<Integer> Js, Is, Os;
        Js = new TreeSet<Integer>();Is = new TreeSet<Integer>();Os = new TreeSet<Integer>();
        st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        for (int i=0;i<N;i++) {
            char c = S.charAt(i);
            if (c=='J') Js.add(i);
            else if (c=='I') Is.add(i);
            else Os.add(i);
        }
        int ans = Integer.MAX_VALUE;
        if (Js.size()>0) {
            int right = -1;
            int left = Js.pollFirst();
            int nLeft = next(Js, K-1, left);
            int nnLeft = -1;
            if (nLeft>=0) {
                nnLeft = next(Os, K, nLeft);
                if (nnLeft>0) {
                    right = next(Is, K, nnLeft);
                }
            }
            if (right>0) ans = Math.min(ans, right-left+1-(3*K));
            while (right>0 && Js.size()>0) {
                left = Js.pollFirst();
                right = -1;
                nLeft = next(Js, K-1, left);
                if (nLeft>=0) {
                    nnLeft = next(Os, K, nLeft);
                    if (nnLeft>0) {
                        right = next(Is, K, nnLeft);
                    }
                }
                if (right>0) ans = Math.min(ans, right-left+1-(3*K));
            } 
        } 
        if (ans==Integer.MAX_VALUE) ans = -1;
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static int next(TreeSet<Integer> s, int n, int curr) {
        int counter = n;
        int toReturn = curr;
        while (counter>0 && s.higher(toReturn)!=null) {
            toReturn = s.higher(toReturn);
            counter--; 
        }
        if (counter>0) return -1;
        return toReturn;
    }
}