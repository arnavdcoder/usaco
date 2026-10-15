import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int N, K;
        StringTokenizer st;
        int [] Arr;
        boolean [] visited;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            boolean yes = true;
            visited = new boolean[N];
            Arr = new int [N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            if (K==1) {
                for (int i=0;i<N;i++) {
                    if (Arr[i]!=i+1) {yes = false;break;}
                }
            } else {
                for (int head=0;head<N;head++) {
                    if (visited[head]) continue;
                    boolean [] v = new boolean[visited.length];
                    int [] reached = new int[N];
                    int curr = head;
                    int steps = 0;
                    boolean cont = false;
                    while (!v[curr]) {
                        if (visited[curr]&&!v[curr]) {cont = true;break;}
                        visited[curr] = true;
                        v[curr] = true;
                        reached[curr] = steps;
                        steps++;
                        curr = Arr[curr]-1;
                    }
                    if (cont) continue;
                    //steps++;
                    int length = steps-reached[curr];
                    //pw.println(steps + " " + reached[curr] + " " + curr + " " + length);
                    if (length!=K) {
                        //pw.println(head+" " + length);
                        yes = false;break;
                    }
                }
            }
            if (yes) pw.println("yes");
            else pw.println("no");
        }
        pw.close();
        br.close();
    }
}