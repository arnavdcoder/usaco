import java.util.*;
import java.io.*;

public class Convention2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        String problem = "convention2.";
        br = new BufferedReader(new FileReader(problem+"in"));
        pw = new PrintWriter(new FileWriter(problem+"out"));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int N = Integer.parseInt(br.readLine());
        int [][] arr = new int [N][3];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
            arr[i][2] = i;
        }
        int [] ind = new int[N];
        Arrays.sort(arr, (a, b)->Integer.compare(a[0], b[0]));
        for (int i=0;i<N;i++) {
            ind[arr[i][2]] = i;
        }
        int ans = 0;
        int end = arr[0][0];
        for (int i=0;i<N;) {
            while (i<N && arr[i][0]<=end) {
                pq.add(arr[i++][2]);
            }
            if (pq.size()==0) {
                end = arr[i][0];
                continue;
            }
            int cur = pq.poll();
            ans = Math.max(ans, end-arr[ind[cur]][0]);
            end+=arr[ind[cur]][1];
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}