import java.util.*;
import java.io.*;

public class C1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] Arr = new int[N];
        int [] pref = new int [N];
        int [] suf = new int [N];
        TreeMap<Integer, Integer> pmap = new TreeMap<Integer, Integer>();
        TreeMap<Integer, Integer> smap = new TreeMap<Integer, Integer>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Arr[i] = Integer.parseInt(st.nextToken());
        }
        pmap.put(Arr[0], 1);
        pref[0] = Arr[0];
        smap.put(Arr[N-1], 1);
        suf[N-1] = Arr[N-1];
        for (int i=1;i<N;i++) {
            //Pref
            pref[i]=pref[i-1];
            int pkey = Arr[i];
            int pval = 1;
            if (Arr[i-1]>Arr[i]) {
                while (pmap.size()>0 && pmap.lastKey()>Arr[i]) {
                    int x = pmap.get(pmap.lastKey());
                    pval+=x;
                    pref[i]-=pmap.lastKey()*x;
                    pmap.pollLastEntry();
                }
            }
            if (pmap.containsKey(Arr[i])) pmap.put(pkey, pmap.get(pkey)+pval);
            else pmap.put(pkey, pval);
            pref[i]+=pval*pkey;
            //Suf
            suf[N-i-1]=suf[N-i];
            int skey = Arr[N-i-1];
            int sval = 1;
            if (Arr[N-i]>Arr[N-i-1]) {
                while (smap.size()>0 && smap.lastKey()>skey) {
                    int x = smap.get(smap.lastKey());
                    sval+=x;
                    suf[N-i-1]-=smap.lastKey()*x;
                    smap.pollLastEntry();
                }
            }
            if (smap.containsKey(skey)) smap.put(skey, smap.get(skey)+sval);
            else smap.put(skey, sval);
            suf[N-i-1]+=sval*skey;
        }
        int ind = 0;
        for (int i=1;i<N;i++) {
            if (pref[i]+suf[i]-Arr[i]>pref[ind]+suf[ind]-Arr[ind]) {
                ind = i;
            }
        }
        pmap.clear();
        smap.clear();
        pmap.put(Arr[0], 1);
        smap.put(Arr[N-1], 1);
        for (int i=1;i<ind;i++) {
            //Pref
            int pkey = Arr[i];
            int pval = 1;
            if (Arr[i-1]>Arr[i]) {
                while (pmap.size()>0 && pmap.lastKey()>Arr[i]) {
                    int x = pmap.get(pmap.lastKey());
                    pval+=x;
                    pmap.pollLastEntry();
                }
            }
            if (pmap.containsKey(Arr[i])) pmap.put(pkey, pmap.get(pkey)+pval);
            else pmap.put(pkey, pval);
        }
        for (int i=N-2;i>ind;i--) {
            //Suf
            suf[i]=suf[i+1];
            int skey = Arr[i];
            int sval = 1;
            if (Arr[i+1]>Arr[i]) {
                while (smap.size()>0 && smap.lastKey()>skey) {
                    int x = smap.get(smap.lastKey());
                    sval+=x;
                    smap.pollLastEntry();
                }
            }
            if (smap.containsKey(skey)) smap.put(skey, smap.get(skey)+sval);
            else smap.put(skey, sval);
        }
        //pw.println(ind);
        String S = "";
        while (pmap.size()>0) {
            int x = pmap.firstKey();
            int y = pmap.get(pmap.firstKey());
            pmap.pollFirstEntry();
            while (y>0) {
                S+=x+" ";
                y--;
            }
        }
        if (ind!=0) S+=Arr[ind];
        else if (ind==0) S=S.substring(0,S.length()-1);
        if (ind==N-1) smap.clear();
        while (smap.size()>0) {
            int x = smap.lastKey();
            int y = smap.get(smap.lastKey());
            smap.pollLastEntry();
            while (y>0) {
                S+=" "+x;
                y--;
            }
        }
        pw.println(S);
        pw.close();
        br.close();
    }
}