import java.util.*;
import java.io.*;

public class C1777 {
    public static void main(String[] args) throws IOException {
        //long one = System.nanoTime();
        ArrayList<ArrayList<Integer>> Factors = new ArrayList<ArrayList<Integer>>();
        for (int i=1;i<100001;i++) {
            Factors.add(new ArrayList<Integer>());
            int increment = i%2 + 1;
            for (int j=1;j<=Math.sqrt(i);j+=increment) {
                if (i%j==0) {
                    Factors.get(i-1).add(j);
                }
                if (j!=i/j) {
                    Factors.get(i-1).add(i/j);
                }
            }
            Collections.sort(Factors.get(i-1));
        }
        //long two = System.nanoTime();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] A;
        int [] F;
        int N, M, l, r, ans, cnt;
        StringTokenizer st;
        //long three = System.nanoTime();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            A = new int [N];
            F = new int [M];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                A[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(A);
            for (int i=0;i<M;i++) {F[i]=0;}
            cnt = 0;
            ans = Integer.MAX_VALUE;
            for (int i=0;i<Factors.get(A[0]-1).size();i++) {
                if (Factors.get(A[0]-1).get(i)-1<M) {
                    F[Factors.get(A[0]-1).get(i)-1]++;cnt++;
                }
                else break;
            }
            if (cnt==M) {
                pw.println(0);continue;
            } 
            l=0;r=0;
            //System.out.println(l + " " + r);
            while (l!=N-1) {
                if (l==r) {
                    r++;
                    //System.out.println(Factors.get(A[r]-1));
                    for (int i=0;i<Factors.get(A[r]-1).size();i++) {
                        if (Factors.get(A[r]-1).get(i)-1<M) {
                            F[Factors.get(A[r]-1).get(i)-1]++;
                            if (F[Factors.get(A[r]-1).get(i)-1]==1) cnt++;
                        }
                        else break;
                    }
                } else if (cnt==M || r==N-1) {
                    for (int i=0;i<Factors.get(A[l]-1).size();i++) {
                        if (Factors.get(A[l]-1).get(i)-1<M) {
                            F[Factors.get(A[l]-1).get(i)-1]--;
                            if (F[Factors.get(A[l]-1).get(i)-1]==0) cnt--;
                        }
                        else break;
                    }
                    l++;
                } else {
                    r++;
                    for (int i=0;i<Factors.get(A[r]-1).size();i++) {
                        if (Factors.get(A[r]-1).get(i)-1<M) {
                            F[Factors.get(A[r]-1).get(i)-1]++;
                            if (F[Factors.get(A[r]-1).get(i)-1]==1) cnt++;
                        }
                        else break;
                    }
                }
                if (cnt==M) {
                    ans = Math.min(A[r]-A[l], ans);
                }
                //System.out.println(l + " " + r);
            }
            if (ans==Integer.MAX_VALUE) ans=-1;
            pw.println(ans);
        }
        //long four = System.nanoTime();
        //System.out.println(two-one+four-three);
        pw.close();
    }
}