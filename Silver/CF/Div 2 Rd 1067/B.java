import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            TreeMap<Integer, Integer> mset = new TreeMap<>();
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i=0;i<2*N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (mset.containsKey(x)) {
                    mset.put(x, mset.get(x)+1);
                } else {
                    mset.put(x, 1);
                }
            }
            ArrayList<Integer> occs = new ArrayList<>();
            for (int key : mset.keySet())
                occs.add(mset.get(key));
            Collections.sort(occs);
            int one =0, two =0;
            boolean lastmaxone = false;
            int numEvens = 0;
            for (int occ : occs) {
                if (occ%2==0) {
                    numEvens++;
                    if (occ%4==0) {
                        if (lastmaxone) {
                            one+=(occ/2)-1;
                            two+=(occ/2)+1;
                        } else {
                            one+=(occ/2)+1;
                            two+=(occ/2)-1;
                        }
                        lastmaxone = !lastmaxone;
                    } else {
                      one+=occ/2;
                      two+=occ/2;
                    }
                }
            }
            int numOdds = 0;
            for (int occ : occs) {
                if (occ%2==1) {
                    numOdds++;
                    if (lastmaxone) {
                        two+=occ;
                    } else {
                        one+=occ;
                    }
                    lastmaxone = !lastmaxone;
                }
            }
            //pw.println(one + " " + two);
            if (Math.abs(one-two)%4==0) {
                pw.println(numEvens*2+numOdds);
            } else {
                pw.println(numEvens*2+numOdds-2);
            }
        }
        pw.close();
    }
}