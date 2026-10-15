import java.util.*;
import java.io.*;

public class Reststops {
    public static void main(String[] args) throws IOException {
        String problem = "reststops.";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader(problem+"in"));
        pw = new PrintWriter(new FileWriter(problem+"out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int L = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int vrel = Integer.parseInt(st.nextToken())-Integer.parseInt(st.nextToken());
        int [][] stops = new int[N][3];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            stops[i] = new int[]{Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), -1};
        }
        br.close();
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i=0;i<N;i++) {
            while (!stack.isEmpty() && stops[stack.peek()][1]<=stops[i][1]) {
                stops[stack.pop()][2] = i;
            }
            stack.push(i);
        }
        //for (int i=0;i<N;i++) pw.println(Arrays.toString(stops[i]));
        int used = 0;
        long ans = 0;
        for (int i=0;i<N;i++) {
            while (stops[i][2]!=-1) i = stops[i][2];
            ans += (long)(stops[i][0]-used)*(vrel)*(stops[i][1]);
            used = stops[i][0];
        }
        pw.println(ans);
        pw.close();
    }
}