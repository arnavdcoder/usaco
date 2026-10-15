import java.util.*;
import java.io.*;

public class Box {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int [] prefmax = new int[N];
            int [] arr = new int[N];
            boolean pos = true;
            for (int i=0;i<N;i++) {
                prefmax[i] = Integer.parseInt(st.nextToken());
                if ((i>0 && prefmax[i]<prefmax[i-1]) || (prefmax[i]<i+1)) {
                    pos = false;
                    break;
                }
            }
            if (!pos) {
                pw.println(-1);
                continue;
            }
            Queue<Integer> valsToUse = new LinkedList<>();
            int index = 1;
            for (int i=0;i<N;i++) {
                if (i==0 || prefmax[i]>prefmax[i-1]) {
                    arr[i] = prefmax[i];
                    while (index<arr[i]) {
                        valsToUse.add(index++);
                    }
                    index++;
                }
                else
                    arr[i] = valsToUse.poll();
            }
            StringBuilder ans = new StringBuilder();
            ans.append(arr[0]);
            for (int i=1;i<N;i++) {
                ans.append(" "+arr[i]);
            }
            pw.println(ans);
        }
        pw.close();
    }
}
