import java.util.*;
import java.io.*;

public class Mountain {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        long [] arr = new long[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        TreeSet<Integer>[] works = new TreeSet[N];
        for (int i=0;i<N;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            works[i] = new TreeSet<>();
        }
        int ans = 0;
        for (int i=0;i<N;i++) {
            int sz = 0;
            int lastAdded = i+1;
            for (int j=i+1;j<N;j++) {
                if (sz==0) {
                    works[i].add(j);
                    sz++;
                } else if ((arr[lastAdded]-arr[i])*(j-i)<=(arr[j]-arr[i])*(lastAdded-i)) {
                    works[i].add(j);
                    lastAdded = j;
                    sz++;
                }
            }
            ans+=sz;
        }
        int Q = Integer.parseInt(br.readLine());
        for (int q=0;q<Q;q++) {
            st = new StringTokenizer(br.readLine());
            int ind = Integer.parseInt(st.nextToken())-1;
            int delta = Integer.parseInt(st.nextToken());
            arr[ind]+=delta;
            for (int i=0;i<ind;i++) {
                int lower = works[i].floor(ind);
                if ((arr[lower]-arr[i])*(ind-i)<=(arr[ind]-arr[i])*(lower-i)) {
                    if (lower!=ind) ans++;
                    works[i].add(ind);
                    Integer next = works[i].higher(ind);
                    while (next!=null && (arr[ind]-arr[i])*(next-i)>(arr[next]-arr[i])*(ind-i)) {
                        works[i].remove(next);
                        next = works[i].higher(ind);
                        ans--;
                    }
                }
            }
            ans-=works[ind].size();
            works[ind].clear();
            int lastAdded = ind+1;
            int sz = 0;
            for (int j=ind+1;j<N;j++) {
                if (sz==0) {
                    works[ind].add(j);
                    sz++;
                } else if ((arr[lastAdded]-arr[ind])*(j-ind)<=(arr[j]-arr[ind])*(lastAdded-ind)) {
                    works[ind].add(j);
                    lastAdded = j;
                    sz++;
                }
            }
            ans+=sz;
            pw.println(ans);
        }
        pw.close();
    }
}