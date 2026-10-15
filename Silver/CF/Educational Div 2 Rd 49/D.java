import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] Cs = new int[N];
        int [] Ns = new int[N];
        boolean [] v = new boolean[N];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Cs[i] = Integer.parseInt(st1.nextToken());
            Ns[i] = Integer.parseInt(st2.nextToken())-1;
            v[i] = false;
        }
        //pw.println(Nsd)
        int ans = 0;
        for (int i=0;i<N;i++) {
            ans+=detectCycle(i, Ns, Cs, v);
            ans = ans;
        }
        pw.println(ans);
        pw.close();
    }
    public static int detectCycle(int head, int [] Ns, int [] Cs, boolean [] v) {
        //System.out.println(head);
        if (v[head]) return 0;
        //System.out.println("entered");
        int ans = Integer.MAX_VALUE;
        int curr = head;
        boolean [] visited = new boolean[v.length];
        visited[head] = true;
        //boolean first = true;
        while (!visited[Ns[curr]]) {
            curr = Ns[curr];
            //System.out.println(head + " " + curr +  " " + v[curr] + " " + visited[curr]);
            if (v[curr]&&!visited[curr]) return 0;
            visited[curr] = true;
            v[curr] = true;
        }
        v[head] = true;
        //System.out.println(head+"reached"+Ns[head]+" " + curr);
        /*String v1 = v.toString();
        String visited1 = visited.toString();
        System.out.println(v1);
        System.out.println(visited1);*/
        int cycleStart = curr;
        curr = Ns[curr];
        ans = Math.min(ans, Cs[curr]);
        while (curr!=cycleStart) {
            curr = Ns[curr];
            ans = Math.min(ans, Cs[curr]);
        }
        return ans;
    }
}