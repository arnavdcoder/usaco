import java.util.*;
import java.io.*;

public class Seq {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            long M = Long.parseLong(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            long mcopy = M;
            ArrayList<Integer> ones = new ArrayList<>();
            int num1s = 0;
            int pos = 0;
            while (mcopy>0) {
                if (mcopy%2==1) {
                    ones.add(pos);
                    num1s++;
                }
                pos++;
                mcopy>>=1;
            }
            if (K==num1s) {
                pw.println(1);
                pw.println(M);
                continue;
            }
            ArrayList<Integer> difs = new ArrayList<>();
                for (int i=0;i<ones.size()-1;i++) {
                    difs.add(ones.get(i)-ones.get(i+1));                    
                }
                Collections.sort(difs);
            for (int l=0;l<30;l++) {
                int looking = K^l;
                for (int i=0;i<l;i++) {
                    looking+=difs.get(i);
                }
                if (looking==0) {
                    
                }
            }
            
        }
    }
}