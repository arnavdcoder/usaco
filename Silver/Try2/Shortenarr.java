import java.util.*;
import java.io.*;

public class Shortenarr {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long k = Long.parseLong(st.nextToken());
            st = new StringTokenizer(br.readLine());
            if (k==0) {
                pw.println(1);
                continue;
            }
            String kstr = Long.toBinaryString(k);
            StringBuilder kbin = new StringBuilder();
            for (int j=0;j<30-kstr.length();j++)
                kbin.append(0);
            kbin.append(kstr);
            long [] arr = new long[N];
            ArrayList<int[]> adj = new ArrayList<>();
            adj.add(new int[]{-1, -1, -1});
            int ans = 3*N;
            for (int i=0;i<N;i++) {
                arr[i] = Long.parseLong(st.nextToken());
                String str = Long.toBinaryString(arr[i]);
                StringBuilder bin = new StringBuilder();
                for (int j=0;j<30-str.length();j++)
                    bin.append(0);
                bin.append(str);
                //Find
                int cur = 0;
                for (int j=0;j<30 && cur>-1;j++) {
                    int xBit = bin.charAt(j)-'0';
                    int kBit = kbin.charAt(j)-'0';
                    if (xBit==0) {
                        if (kBit==0) {
                            int curprime = adj.get(cur)[2];
                            if (curprime>-1 && adj.get(curprime)[0]>-1) {
                                ans = Math.min(ans, i-adj.get(curprime)[0]+1);
                            }
                            cur = adj.get(cur)[1];
                        } else {
                            cur = adj.get(cur)[2];
                        }
                    } else {
                        if (kBit==0) {
                            int curprime = adj.get(cur)[1];
                            if (curprime>-1 && adj.get(curprime)[0]>-1) {
                                ans = Math.min(ans, i-adj.get(curprime)[0]+1);
                            }
                            cur = adj.get(cur)[2];
                        } else {
                            cur = adj.get(cur)[1];
                        }
                    }
                }
                if (cur>-1 && adj.get(cur)[0]>-1) {
                    ans = Math.min(ans, i-adj.get(cur)[0]+1);
                }
                //Add
                cur = 0;
                for (int j=0;j<bin.length();j++) {
                    int index = bin.charAt(j)-'0'+1;
                    adj.get(cur)[0] = Math.max(adj.get(cur)[0], i);
                    if (adj.get(cur)[index]==-1) {
                        adj.get(cur)[index]=adj.size();
                        adj.add(new int[]{i, -1, -1});
                        cur = adj.size()-1;
                    } else {
                        cur = adj.get(cur)[index];
                        adj.get(cur)[0] = Math.max(adj.get(cur)[0], i);
                    }
                }
            }
            pw.println(ans==3*N ? -1 : ans);
        }
        pw.close();
        br.close();
    }
}