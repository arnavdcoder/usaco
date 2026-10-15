import java.util.*;
import java.io.*;

public class Lemonade {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("lemonade.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("lemonade.out"));
        int N = Integer.parseInt(br.readLine());
        long [] Cs = new long [N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Cs[i] = -Long.parseLong(st.nextToken());
        }
        br.close();
        Arrays.sort(Cs);
        for (int i=0;i<N;i++) {
            Cs[i] = -Cs[i];
        }
        ArrayList<Long> Ans = new ArrayList<Long>();
        for (int i=0;i<N;i++) {
            if (Ans.size()<=Cs[i]) {
                Ans.add(Cs[i]);
            } else {break;}
        }
        pw.println(Ans.size());
        pw.close();
    }
}