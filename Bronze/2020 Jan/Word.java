import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Word {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("word.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("word.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        String [] STR = new String[N];
        st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<N;i++) {
            STR[i] = st.nextToken();
        }
        ArrayList<String> Rows = new ArrayList<String>();
        for (int i=0;i<N;i++) {
            String S = STR[i];
            i++;
            if (i>=N) {Rows.add(S);break;}
            int spaces = 0;
            while (i<N) {
                int Q = S.length() + STR[i].length() - spaces;
                if (Q<=K) {
                    S+=" ";
                    spaces++;
                    S+=STR[i];
                } else {i--;break;}
                i++;
            }
            Rows.add(S);
        }
        for (String el : Rows) {pw.println(el);}
        pw.close();
    }
}