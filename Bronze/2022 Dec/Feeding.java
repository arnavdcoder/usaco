import java.util.*;
import java.io.*;
import java.lang.*;

public class Feeding {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int t=0;t<T;t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int check = 2*K + 1;
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            char [] input = new char[N];
            for (int i=0;i<N;i++) {
                input[i] = S.charAt(i);
            }
            char [] ans = new char[N];
            Arrays.fill(ans, '.');
            for (int i=0;i<N;i++) {
                if (input[i]==',') {continue;}
                char firstChar = input[i];
                int maxind = i;
                int minind = i;
                input[i] = ',';
                for (int j=i+1;j<i+check;j++) {
                    if (j>=N) {break;}
                    if (input[j]==firstChar) {
                        maxind = j;input[j] = ',';
                    }
                }
                double average = (minind + maxind)/2;
                int pos1 = (int)Math.ceil(average);
                int pos2 = pos1-1; int pos3 = pos1+1;
                if (ans[pos1]=='.') {ans[pos1] = firstChar;}
                else if (ans[pos2]=='.') {ans[pos2] = firstChar;}
                else {ans[pos3] = firstChar;}
            }
            int answer = 0;
            String strans = "";
            for (char C : ans) {
                if (C!='.') {answer++;}
                strans+=C;
            }
            pw.println(answer);
            pw.println(strans);
        }
        br.close();
        pw.close();
    }
}