import java.util.*;
import java.io.*;

public class Abc {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] Arr;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Arr = new int [N];
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(Arr);
            ArrayList<Ans> pos = new ArrayList<Ans>();
            int [] ans = new int[3];
            int ind = 0;
            for (int i=0;i<10;i++) {
                ind = 0;
                assign(ind, i, ans, Arr);
                for (int j=0;j<10;j++) {
                    ind = 1;
                    assign(ind, j, ans, Arr);
                    if (ans[0]>ans[1]) continue;
                    for (int k=0;k<10;k++) {
                        ind = 2;
                        assign(ind, k, ans, Arr);
                        if (ans[1]>ans[2]) continue;
                        boolean ta = true;
                        for (int l=0;l<N;l++) {
                            if (!(Arr[l]==ans[0]||Arr[l]==ans[1]||Arr[l]==ans[2]||Arr[l]==ans[0]+ans[1]||Arr[l]==ans[0]+ans[2]||Arr[l]==ans[1]+ans[2]||Arr[l]==ans[0]+ans[1]+ans[2])) {
                                ta = false;
                                break;
                            }
                        }
                        if (ta) {
                            Arrays.sort(ans);
                            pos.add(new Ans(ans));
                        }
                    }
                }
            }
            int decrement = 0;
            Collections.sort(pos);
            for (int i=0;i<pos.size();i++) {
                Ans og = pos.get(i);
                i++;
                while (i<pos.size() && pos.get(i).equals(og)) {i++;decrement++;}
                i--;
            }
            pw.println(pos.size()-decrement);
        }
        pw.close();
        br.close();
    }
    public static void assign(int ind, int val, int [] a, int [] act) {
        if (val==0) {
            a[ind] = act[0];
        } else if (val==1) {
            a[ind] = act[1];
        } else if (val==2) {
            a[ind] = act[2];
        } else if (val==3) {
            a[ind] = act[3];
        } else if (val==4) {
            a[ind] = act[1]-act[0];
        } else if (val==5) {
            a[ind] = act[2]-act[0];
        } else if (val==6) {
            a[ind] = act[2]-act[1];
        } else if (val==7) {
            a[ind] = act[3]-act[0];
        } else if (val==8) {
            a[ind] = act[3]-act[1];
        } else {
            a[ind] = act[3]-act[2];
        }
    }
}
class Ans implements Comparable<Ans> {
    int a;
    int b;
    int c;
    public Ans(int [] a) {
        this.a = a[0];
        this.b = a[1];
        this.c = a[2];
    }
    public int compareTo(Ans an) {
        if (an.a!=a) return Integer.compare(a, an.a);
        else if (an.b!=b) return Integer.compare(b, an.b);
        else return Integer.compare(c, an.c);
    }
    public boolean equals(Ans o) {
        return a==o.a&&b==o.b&&c==o.c;
    }
}