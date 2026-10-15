import java.util.*;
import java.io.*;

public class E1872 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        //TreeSet<Long> set = new TreeSet<Long>();
        //for (int i=0;i<=30;i++) {set.add(((long)(1))<<i);}
        int T = Integer.parseInt(br.readLine());
        ArrayList<Long> Queries = new ArrayList<Long>();
        ArrayList<Integer> Indices = new ArrayList<Integer>();
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            Queries.clear();Indices.clear();
            int N = Integer.parseInt(br.readLine());
            long [] Arr = new long[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {Arr[i] = Long.parseLong(st.nextToken());}
            String S = br.readLine();
            int Q = Integer.parseInt(br.readLine());
            for (int q=0;q<Q;q++) {
                st = new StringTokenizer(br.readLine());
                if (st.nextToken().equals("2")) {
                    char g = st.nextToken().charAt(0);
                    int cnt = 0;
                    for (char c : S.toCharArray()) {
                        if (c==g) {Indices.add(cnt);}
                        cnt++;
                    }
                    if (Indices.size()==0) {Queries.add((long)0);}
                    else if (Indices.size()==1) {Queries.add(Arr[Indices.get(0)]);}
                    else {
                        long ans = Arr[Indices.get(0)]^Arr[Indices.get(1)];
                        for (int i=2;i<Indices.size();i++) {
                            ans^=Indices.get(i);
                        }
                        Queries.add(ans);
                    }
                } else {
                    int l = Integer.parseInt(st.nextToken());
                    int r = Integer.parseInt(st.nextToken());
                    S = S.substring(0, l) + not(S.substring(l, r+1));
                    if (r+1<N) { S+=S.substring(r+1);}
                }
            }
            for (long x : Queries) {pw.print(x + " ");}
            pw.println();
        }
        pw.close();
        br.close();
    }
    public static String not(String s) {
        int i = ~Integer.parseInt(s, 2);
        String tmp = Integer.toBinaryString(i);
        s = tmp.substring(tmp.length()- s.length());
        return s;
    }    
}