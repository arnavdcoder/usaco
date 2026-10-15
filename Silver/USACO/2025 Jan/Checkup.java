import java.util.*;
import java.io.*;

public class Checkup {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        Num.N = N;
        TreeMap<Integer, TreeSet<Integer>> a = new TreeMap<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            int x = Integer.parseInt(st.nextToken());
            if (!a.containsKey(x)) a.put(x, new TreeSet<Integer>());
            a.get(x).add(i);
        }
        TreeMap<Integer, Num> b = new TreeMap<>();
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            int x = Integer.parseInt(st.nextToken());
            if (!b.containsKey(x)) b.put(x, new Num(x));
            b.get(x).set.add(i);
            b.get(x).list.add(i);
        }
        long ans = 0;
        for (int key : b.keySet()) b.get(key).makeSums();
        for (int key : a.keySet()) {
            if (!b.containsKey(key)) continue;
            for (int ind : a.get(key)) {
                if (b.get(key).set.lower(ind)!=null) {
                    int pli = b.get(key).set.lower(ind);
                    int a_i, i;
                    pli = Collections.binarySearch(b.get(key).list, pli);
                    if (b.get(key).set.higher(N-ind-1)!=null && b.get(key).set.higher(N-ind-1)<ind) {
                        a_i = b.get(key).set.higher(N-ind-1);
                        i = Collections.binarySearch(b.get(key).list, a_i);
                        ans+=b.get(key).pref[i]+(long)(pli+1-i)*(N-ind);
                    } else {
                        ans+=b.get(key).pref[pli+1];
                    }
                    
                }
                if (b.get(key).set.higher(ind)!=null) {
                    int sli = b.get(key).set.higher(ind);
                    int a_i, i;
                    int sli2 = b.get(key).set.size()-Collections.binarySearch(b.get(key).list, sli);
                    int sli3 = Collections.binarySearch(b.get(key).list, sli);
                    if (b.get(key).set.lower(N-ind-1)!=null && b.get(key).set.lower(N-ind-1)>ind) {
                        a_i = b.get(key).set.lower(N-ind-1);
                        i = Collections.binarySearch(b.get(key).list, a_i);
                        ans+=b.get(key).suf[i+1]+(long)(/*i+1*/i-sli3+1)*(ind+1);
                    } else {
                        ans+=b.get(key).suf[b.get(key).set.size()-sli2];
                    }
                    //ans+=b.get(key).suf[i+1]+(sli-i+1)*(ind+1);
                }
                if (b.get(key).set.contains(ind)) {
                    ans+=Math.min(ind+1, N-ind);
                    ans+=(long)(ind)*(ind+1)/2;
                    ans+=(long)(N-ind-1)*(N-ind)/2;
                }
            }
        }
        pw.println(ans);
        pw.close();
    }
    static class Num {
        static int N;
        int x;
        TreeSet<Integer> set;
        ArrayList<Integer> list;
        long [] pref, suf;
        public Num(int x) {
            this.x = x;
            set = new TreeSet<>();
            list = new ArrayList<>();
        }
        public void makeSums() {
            pref = new long[set.size()+1];
            pref[0] = 0;
            for (int i=1;i<set.size()+1;i++) {
                pref[i] = pref[i-1]+list.get(i-1)+1;
            }
            suf = new long[set.size()+1];
            suf[set.size()] = 0;
            for (int i=set.size()-1;i>=0;i--) {
                suf[i] = suf[i+1] + N-list.get(i);
            }
        }
    }
}