import java.util.*;
import java.io.*;

public class Servalkaibuffet {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            StringTokenizer st =  new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            Stack<Integer> divs = new Stack<>(); 
            divs.push(N);
            int ind = N-K;
            while (ind>0) {
                divs.push(ind);
                ind-=K+1;
            }
            st = new StringTokenizer(br.readLine());
            PriorityQueue<Integer> elements = new PriorityQueue<>(Comparator.reverseOrder());
            long ans = 0; ind = 0;
            while (!divs.isEmpty()) {
                if (divs.peek()==N) break;
                while (ind<divs.peek()) {
                    elements.add(Integer.parseInt(st.nextToken())); ind++;
                }
                ans+=elements.poll(); divs.pop();
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}
