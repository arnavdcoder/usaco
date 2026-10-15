import java.util.*;
import java.io.*;

public class Cowlibi2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            ArrayList<Integer> JJ, NN, NJ, JN;
            JJ = new ArrayList<>();
            NN = new ArrayList<>();
            NJ = new ArrayList<>();
            JN = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            String L = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String R = st.nextToken();
            for (int i=0;i<N;i++) {
                if (L.charAt(i)=='J') {
                    if (R.charAt(i)=='J') {
                        JJ.add(i+1);
                    } else {
                        JN.add(i+1);
                    }
                } else {
                    if (R.charAt(i)=='J') {
                        NJ.add(i+1);
                    } else {
                        NN.add(i+1);
                    }
                }
            }
            int a = NJ.size(); int b = JJ.size(); int c = JN.size(); int d = NN.size();
            int sum = a+b+c+d;
            if ((sum==a+c+b && a==c && (a&1)==0)||(sum==b)||(sum==d && (d&1)==0)||
                (a==c && ((a+d)&1)==0)) {
                pw.println("YES");
            } else pw.println("NO");
        }
        pw.close();
    }
}