import java.util.*;
import java.io.*;

public class C {
    static long mod = 998244353;
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            StringTokenizer st =new StringTokenizer(br.readLine());
            int [] a = new int[N];
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());    
            }
            int [] l = new int[N];
            int liars = 0;
            long ans = 1;
            TreeSet<Integer> Indices = new TreeSet<>();
            for (int i=0;i<N;i++) {
                if (a[i]!=liars) {
                    liars++;
                    l[i]++;
                    if (i!=0 && a[i-1]+1==a[i]) Indices.add(i); 
                    if (i!=0 && l[i]==l[i-1]) {ans--;break;}
                }
            }
            //System.out.println(Arrays.toString(l));
            //System.out.println(Indices.toString());
            boolean exit = ans==0;
            while (Indices.size()>0 && !exit) {
                int mult = 2;
                int ind = Indices.pollFirst();
                while (Indices.size()>0 && Indices.first()==ind+2) {
                    ind = Indices.pollFirst();
                    mult++;
                }
                ans*=mult;
                ans%=mod;
            }
            if (l[N-1]==0 && (N==1 || l[N-2]==0)) {
                ans*=2;
                ans%=mod;
            }
            if (l[0]==1 || N==1) {
                pw.println(ans);
                continue;
            }
            l = new int[N];
            l[0] = 1;
            liars = 1;
            long add = 1;
            Indices.clear();
            for (int i=1;i<N;i++) {
                if (a[i]!=liars) {
                    liars++;
                    l[i]++;
                    if (i!=0 && a[i-1]+1==a[i]) Indices.add(i); 
                    if (i!=0 && l[i]==l[i-1]) {add--;break;}
                }
            }
            //System.out.println(Arrays.toString(l));
            //System.out.println(Indices.toString());
            exit = add==0;
            while (Indices.size()>0 && !exit) {
                int mult = 2;
                int ind = Indices.pollFirst();
                if (ind==2) mult--;
                while (Indices.size()>0 && Indices.first()==ind+2) {
                    ind = Indices.pollFirst();
                    mult++;
                }
                add*=mult;
                add%=mod;
            }
            if (l[N-1]==0 && (N==1 || l[N-2]==0)) {
                add*=2;
                add%=mod;
            }
            pw.println((add+ans)%mod);
        }
        pw.close();
        br.close();
    }
}