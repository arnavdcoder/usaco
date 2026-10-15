import java.util.*;
import java.io.*;

public class Cielduel {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        ArrayList<Integer> atk = new ArrayList<>();
        ArrayList<Integer> def = new ArrayList<>();
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            if (st.nextToken().equals("ATK")) {
                atk.add(Integer.parseInt(st.nextToken()));
            } else {
                def.add(Integer.parseInt(st.nextToken()));
            }
        }
        int [] ciel = new int[M];
        for (int i=0;i<M;i++) {
            ciel[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(ciel);
        Collections.sort(atk);
        Collections.sort(def);
        long max = 0;
        for (int k=1;k<=Math.min(M, atk.size());k++) {
            long cur = 0;
            boolean works = true;
            for (int i=0;i<k;i++) {
                works &= ciel[M-i-1]>=atk.get(k-i-1);
                cur += ciel[M-i-1]-atk.get(k-i-1);
            }
            if (works) max = Math.max(cur, max);
            else break;
        }
        //pw.println(max);
        TreeMap<Integer, Integer> multiset = new TreeMap<>();
        for (int x : ciel) {
            if (!multiset.containsKey(x))
                multiset.put(x, 0);
            multiset.put(x, multiset.get(x)+1);
        }
        boolean pos = true;
        for (int x : def) {
            Integer next = multiset.higherKey(x);
            if (next==null) pos = false;
            else {
                multiset.put(next, multiset.get(next)-1);
                if (multiset.get(next)<1) multiset.remove(next);
            }
        }
        ArrayList<Integer> rem = new ArrayList<>();
        for (int key : multiset.keySet()) {
            for (int i=0;i<multiset.get(key);i++)
                rem.add(key);
        }
        long score = 0;
        Collections.sort(rem);
        for (int i=0;i<atk.size();i++) {
            if (atk.size()>rem.size()) break;
            pos &= atk.get(atk.size()-i-1)<=rem.get(rem.size()-i-1);
            score += rem.get(rem.size()-i-1)-atk.get(atk.size()-i-1);
        }
        for (int i=0;i<rem.size()-atk.size();i++)
            score+=rem.get(i);
        if (pos) max = Math.max(score, max);
        pw.println(max);
        pw.close();
    }
}