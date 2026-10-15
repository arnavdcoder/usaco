import java.util.*;
import java.io.*;

public class Targetprac {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        TreeMap<Integer, Integer> suffixm2 = new TreeMap<>();
        TreeMap<Integer, Integer> suffixm1 = new TreeMap<>();
        TreeMap<Integer, Integer> suffix = new TreeMap<>();
        TreeMap<Integer, Integer> suffixp1 = new TreeMap<>();
        TreeMap<Integer, Integer> suffixp2 = new TreeMap<>();
        TreeSet<Integer> sm2t = new TreeSet<>();
        TreeSet<Integer> sm1t = new TreeSet<>();
        TreeSet<Integer> star = new TreeSet<>();
        TreeSet<Integer> sp1t = new TreeSet<>();
        TreeSet<Integer> sp2t = new TreeSet<>();
        int T = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        TreeSet<Integer> targets = new TreeSet<>();
        for (int i=0;i<T;i++) targets.add(Integer.parseInt(st.nextToken()));
        int [] pos = new int[C+1];
        st = new StringTokenizer(br.readLine());
        br.close();
        String s = st.nextToken();
        for (int i=1;i<=C;i++) {
            char c = s.charAt(i-1);
            pos[i] = pos[i-1];
            if (c=='L') pos[i]--;
            else if (c=='R') pos[i]++;
        }
        for (int i=C;i>0;i--) {
            if (pos[i]==pos[i-1]) {
                // -2
                int delta = -2;
                if (!sm2t.contains(pos[i]+delta) && targets.contains(pos[i]+delta)) {
                    suffixm2.put(i, pos[i]+delta);
                    sm2t.add(pos[i]+delta);
                }
                // -1
                delta = -1;
                if (!sm1t.contains(pos[i]+delta) && targets.contains(pos[i]+delta)) {
                    suffixm1.put(i, pos[i]+delta);
                    sm1t.add(pos[i]+delta);
                }
                // 0
                delta = 0;
                if (!star.contains(pos[i]+delta) && targets.contains(pos[i]+delta)) {
                    suffix.put(i, pos[i]+delta);
                    star.add(pos[i]+delta);
                }
                // +1
                delta = 1;
                if (!sp1t.contains(pos[i]+delta) && targets.contains(pos[i]+delta)) {
                    suffixp1.put(i, pos[i]+delta);
                    sp1t.add(pos[i]+delta);
                }
                // +2
                delta = 2;
                if (!sp2t.contains(pos[i]+delta) && targets.contains(pos[i]+delta)) {
                    suffixp2.put(i, pos[i]+delta);
                    sp2t.add(pos[i]+delta);
                }
            }
        }
        TreeSet<Integer> pref = new TreeSet<>();
        int maxExp = max(sm2t.size(), sm1t.size(), star.size(), sp1t.size(), sp2t.size());
        //int maxExp = 0;
        for (int i=1;i<=C;i++) {
            //fix
            if (suffixm2.containsKey(i)) {
                sm2t.remove(suffixm2.get(i));
                suffixm2.remove(i);
            }
            if (suffixm1.containsKey(i)) {
                sm1t.remove(suffixm1.get(i));
                suffixm1.remove(i);
            }
            if (suffix.containsKey(i)) {
                star.remove(suffix.get(i));
                suffix.remove(i);
            }
            if (suffixp1.containsKey(i)) {
                sp1t.remove(suffixp1.get(i));
                suffixp1.remove(i);
            }
            if (suffixp2.containsKey(i)) {
                sp2t.remove(suffixp2.get(i));
                suffixp2.remove(i);
            }
            //check
            //Set to Left
            int curDif = pos[i]-pos[i-1];
            int hit = (pos[i]==pos[i-1] && targets.contains(pos[i])) ? -1 : 0;
            int newDif = -1;
            int adj = newDif-curDif;
            TreeSet<Integer> set = star;
            if (adj==-2) set = sm2t;
            else if (adj==-1) set = sm1t;
            else if (adj==1) set = sp1t;
            else if (adj==2) set = sp2t;
            if (hit==-1 && (pref.contains(pos[i-1]) || set.contains(pos[i-1]))) {
                hit = 0;
            }
            maxExp = Math.max(maxExp, pref.size()+hit+set.size());
            //Set to Right
            curDif = pos[i]-pos[i-1];
            hit = (pos[i]==pos[i-1] && targets.contains(pos[i])) ? -1 : 0;
            newDif = 1;
            adj = newDif-curDif;
            set = star;
            if (adj==-2) set = sm2t;
            else if (adj==-1) set = sm1t;
            else if (adj==1) set = sp1t;
            else if (adj==2) set = sp2t;
            if (hit==-1 && (pref.contains(pos[i-1]) || set.contains(pos[i-1]))) {
                hit = 0;
            }
            maxExp = Math.max(maxExp, pref.size()+hit+set.size());
            //Set to Fire
            curDif = pos[i]-pos[i-1];
            hit = (pos[i]==pos[i-1] && targets.contains(pos[i])) ? 0 : 1;
            newDif = 0;
            adj = newDif-curDif;
            set = star;
            if (adj==-2) set = sm2t;
            else if (adj==-1) set = sm1t;
            else if (adj==1) set = sp1t;
            else if (adj==2) set = sp2t;
            if (hit==1 && (pref.contains(pos[i-1]) || set.contains(pos[i-1]))) {
                hit = 0;
            } else if (hit==0 && !(pref.contains(pos[i-1]) || set.contains(pos[i-1]))) {
                hit = 1;
            }
            maxExp = Math.max(maxExp, pref.size()+hit+set.size());
            //add
            if (pos[i]==pos[i-1] && targets.contains(pos[i]) && !pref.contains(pos[i])) {
                pref.add(pos[i]);
                sm2t.remove(pos[i]);
                sm1t.remove(pos[i]);
                star.remove(pos[i]);
                sp1t.remove(pos[i]);
                sp2t.remove(pos[i]);
            }
            
        }
        pw.println(maxExp);
        pw.close();
    }
    public static int max(int a, int b, int c, int d, int e) {
        return Math.max(a, Math.max(b, Math.max(c, Math.max(d, e))));
    }
}