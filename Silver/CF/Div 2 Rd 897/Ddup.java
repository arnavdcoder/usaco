import java.util.*;
import java.io.*;

public class Ddup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u = 0; u < T; u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            boolean yes = true;
            boolean[] visited = new boolean[N];
            int[] Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            if (K == 1) {
                for (int i = 0; i < N; i++) {
                    if (Arr[i] != i + 1) {
                        yes = false;
                        break;
                    }
                }
            } else {
                for (int head = 0; head < N; head++) {
                    if (visited[head]) continue;
                    Map<Integer, Integer> reached = new HashMap<>();
                    Set<Integer> v = new HashSet<>();
                    int curr = head;
                    int steps = 0;
                    boolean cont = false;
                    while (!v.contains(curr)) {
                        if (visited[curr] && !v.contains(curr)) {
                            cont = true;
                            break;
                        }
                        visited[curr] = true;
                        v.add(curr);
                        reached.put(curr, steps);
                        steps++;
                        curr = Arr[curr] - 1;
                    }
                    if (cont) continue;
                    int length = steps - reached.get(curr);
                    if (length != K) {
                        yes = false;
                        break;
                    }
                }
            }
            pw.println(yes ? "yes" : "no");
        }
        br.close();
        pw.close();
    }
}

