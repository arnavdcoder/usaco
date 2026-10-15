import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        PriorityQueue<Long> pq = new PriorityQueue<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int numRemoved = 0;
        long health = 0;
        for (int i=0;i<N;i++) {
            long pot = Long.parseLong(st.nextToken());
            pq.add(pot);
            health+=pot;
            while (health<0) {
                health-=pq.poll();
                numRemoved++;
            }
        }
        pw.println(N-numRemoved);
        pw.close();
        br.close();
    }
}