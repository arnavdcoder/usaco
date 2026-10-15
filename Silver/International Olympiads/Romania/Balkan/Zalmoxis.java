import java.util.*;
import java.io.*;

public class Zalmoxis {
    public static void main(String[] args) throws IOException{
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st =new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [] a = new int[N+1];
        int [] act = new int[N+1];
        int [] nxt = new int[N+2];
        int [] prev = new int[N+2];
        boolean [] v = new boolean[N];
        st = new StringTokenizer(br.readLine());
        for (int i=1;i<=N;i++) {
            a[i] = Integer.parseInt(st.nextToken());
            act[i] = a[i];
            nxt[i] = i+1;
            prev[i] = i-1;
        }
        for (int i=1;i<=N;i++) {
            int ind = i;
            boolean one = prev[ind]>=0 && act[ind]==act[prev[ind]];
            boolean two = nxt[ind]<N && act[ind]==act[nxt[ind]];
            while (one||two) {
                act[ind]++;
                if (one) {
                    nxt[prev[prev[ind]]] = ind;
                    prev[prev[ind]] = -1;
                    nxt[prev[ind]] = N+1;
                    act[prev[ind]] = 0;
                    prev[ind]--;
                } else if (two) {
                    prev[nxt[nxt[ind]]] = ind;
                    prev[nxt[ind]] = -1;
                    nxt[nxt[ind]] = N+1;
                    act[nxt[ind]] = 0;
                    nxt[ind]++;
                    i++;
                }
                one = prev[ind]>=1 && act[ind]==act[prev[ind]];
                two = nxt[ind]<=N && act[ind]==act[nxt[ind]];
            }
        }
        System.out.println(Arrays.toString(act));
        System.out.println(Arrays.toString(prev));
        System.out.println(Arrays.toString(nxt));
    }
}