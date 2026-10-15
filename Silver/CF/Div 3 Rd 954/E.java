import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        Num [] Arr;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            Num.k = K;
            Arr = new Num[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = new Num(Integer.parseInt(st.nextToken()));
            }
            Arrays.sort(Arr);
            ArrayList<Integer> ps = new ArrayList<Integer>();
            ps.add(0);
            //for (Num x : Arr) {System.out.print(x.n+" ");}
            //System.out.println();
            //System.out.println(0);
            for (int i=0;i<N;i++) {
                if (Arr[i].n%K!=Arr[ps.get(ps.size()-1)].n%K) {
                    ps.add(i);
                    //System.out.println(i);
                }
            }
            int index = 0;
            int currI = 0;
            long ans = 0;
            boolean skip = false;
            boolean nT = false;
            while (currI<ps.size()) {
                boolean even;
                int len;
                if (currI+1>=ps.size()) {
                    len = N-ps.get(currI);
                }
                else {
                    len = ps.get(currI+1)-ps.get(currI);
                }
                
                even = len%2==0;
                long toAdd = 0;
                if (even) {
                    //even = even;
                    index = ps.get(currI);
                    while (index<N-1 && Arr[index+1].n%K==Arr[ps.get(currI)].n%K) {
                        toAdd+=Arr[index+1].n-Arr[index].n;
                        index+=2;
                    }
                } else {
                    if (skip) {nT=true;break;}
                    skip = true;
                    long [] Prefix = new long[(len+1)/2];
                    long [] Suffix = new long[(len+1)/2];
                    Prefix[0] = 0;
                    Suffix[Suffix.length-1] = 0;
                    int counter = 1;
                    while (index<N-1 && Arr[index+1].n%K==Arr[ps.get(currI)].n%K) {
                        Prefix[counter] = Prefix[counter-1] + Arr[index+1].n - Arr[index].n;
                        index+=2;counter++;
                    }
                    counter-=2;
                    while (index>ps.get(currI)) {
                        Suffix[counter] = Suffix[counter+1] + Arr[index].n - Arr[index-1].n;
                        index-=2;counter--;
                    }
                    //System.out.println(Arrays.toString(Prefix));
                    //System.out.println(Arrays.toString(Suffix));
                    toAdd = Integer.MAX_VALUE;
                    counter = 0;
                    while (counter<Prefix.length) {
                        toAdd = Math.min(toAdd, Prefix[counter]+Suffix[counter]);
                        counter++;
                    }
                    if (len==1) toAdd = 0;
                }
                //System.out.println(toAdd);      
                ans+=toAdd;
                currI++;
            }
            if (nT) pw.println(-1);
            else pw.println(ans/K);
        }
        pw.close();
    }
}
class Num implements Comparable<Num> {
    static int k;
    int n;
    public Num(int x) {
        n = x;
    }
    public int compareTo(Num o) {
        if (n%k==o.n%k) return Integer.compare(n, o.n);
        else return Integer.compare(n%k, o.n%k);
    }
    
}