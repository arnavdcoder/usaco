import java.util.*;
import java.io.*;

public class Cowlibi2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        while (T-->0) {
            ArrayList<Integer> ones = new ArrayList<>();
            ArrayList<Integer> twos = new ArrayList<>();
            ArrayList<Integer> threes = new ArrayList<>();
            ArrayList<Integer> fours = new ArrayList<>();
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            String L = st.nextToken();
            st = new StringTokenizer(br.readLine());
            String R = st.nextToken();
            for (int i=0;i<N;i++) {
                if (L.charAt(i)=='J') {
                    if (R.charAt(i)=='J') {
                        ones.add(i+1);
                    } else {
                        twos.add(i+1);
                    }
                } else {
                    if (R.charAt(i)=='J') {
                        fours.add(i+1);
                    } else {
                        threes.add(i+1);
                    }
                }
            }
            if ((threes.size()+twos.size())%2==0 && twos.size()==fours.size()
                && !(ones.size()>0 && threes.size()>0 && twos.size()==0)) {
                pw.println("YES");
            } else {
                pw.println("NO");
                continue;
            }
            if (C==0) continue;
            StringBuilder jn = new StringBuilder();
            boolean john = true;
            int [] order = new int[N]; int ind = 0;
            for (int cow : ones) {
                jn.append(john?'J':'N');
                order[ind++] = cow;
            }
            int lastcow = -1;
            if (twos.size()>0) {
                lastcow = twos.remove(twos.size()-1);
                jn.append(john?'J':'N'); john = !john;
                order[ind++] = lastcow;
            }
            for (int cow : threes) {
                jn.append(john?'J':'N'); john = !john;
                order[ind++] = cow;
                lastcow = cow;
            }
            int nextcow = -1;
            if (fours.size()>0) {
                nextcow = fours.remove(fours.size()-1);
                jn.append(john?'J':'N');
                order[ind++] = nextcow;
                lastcow = nextcow;
            }
            while (twos.size()>0) {
                nextcow = twos.remove(twos.size()-1);
                jn.append(john?'J':'N'); john = !john;
                order[ind++] = nextcow;
                lastcow = nextcow;
                nextcow = fours.remove(fours.size()-1);
                jn.append(john?'J':'N');
                order[ind++] = nextcow;
                lastcow = nextcow;
            }
            StringBuilder ord = new StringBuilder();
            ord.append(order[0]);
            for (int i=1;i<N;i++) ord.append(" "+order[i]);
            pw.println(ord);
            pw.println(jn);
        }
        pw.close();
        br.close();
    }
}
