import java.util.*;
import java.io.*;

public class Mushrooms {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int [] Arr = new int[N];
            ArrayList<Integer> S = new ArrayList<Integer>();
            for (int i=0;i<N;i++) {Arr[i] = Integer.parseInt(st.nextToken());S.add(Arr[i]);}
            int [] P = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {P[i] = Integer.parseInt(st.nextToken());}
            Collections.sort(S);
            long ans = 0;
            int ansnval = 1;
            int nval = 1;
            //System.out.println("hi");
            while (S.size()>nval) {
                if (nval>1) {
                    S.remove(S.indexOf(Arr[P[nval-2]-1]));
                    //System.out.println(Arr[P[nval-2]-1]);
                } 
                //System.out.println(S.size() + " " + nval);
                //if (!(S.size()>nval)) {break;}
                if ((nval*S.get(S.size()-nval))>ans) {
                    ans = nval*S.get(S.size()-nval);
                    ansnval = nval;
                }
                nval++;
            }
            pw.println(ans + " " + ansnval);
        }
        pw.close();
        br.close();   
    }
}