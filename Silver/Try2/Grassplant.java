import java.util.*;
import java.io.*;

public class Grassplant {
    public static void main(String[] args) throws IOException {
        String problem = "planting.";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader(problem+"in"));
        int N = Integer.parseInt(br.readLine());
        int [] ans = new int[N];
        Arrays.fill(ans, 1);
        int print = 1;
        for (int i=1;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            print = Math.max(++ans[a], ++ans[b]);
        }
        PrintWriter pw = new PrintWriter(new FileWriter(problem+"out"));
        pw.println(print);
        pw.close();
        br.close();
    }
}