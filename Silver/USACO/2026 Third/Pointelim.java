import java.util.*;
import java.io.*;

public class Pointelim {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            int N = Integer.parseInt(br.readLine());
            int[] xs = new int[N];
            TreeMap<Integer, Integer> ys = new TreeMap<>();
            for (int i=0;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                xs[i] = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                if (ys.containsKey(y)) ys.put(y, ys.get(y)+1);
                else ys.put(y, 1);
            }
            Arrays.sort(xs); boolean pos = true;
            int t1 = 0; int t2 = 0; int t12 = 0;
            while (!ys.isEmpty()) {
                int y1 = ys.firstKey();
                int occ1 = ys.pollFirstEntry().getValue();
                if (!ys.isEmpty() && ys.firstKey()==y1+1) {
                    int occ2 = ys.firstEntry().getValue();
                    if (occ1>occ2 && (occ1-occ2)%2==1) {
                        t12+=(occ2-1)/2; occ1-=((occ2-1)/2)*2; occ2-=((occ2-1)/2)*2;
                        t1+=occ1/2; occ1-=(occ1/2)*2;
                        if (occ1%2==1) {
                            t2++;
                            occ2--;
                        }
                        if (occ2>0) ys.put(y1+1, occ2);
                    } else if (occ1>occ2) {
                        ys.pollFirstEntry();
                        t12+=occ2/2; t2+=occ2%2;
                        t1+=(occ1-occ2)/2;
                    } else {
                        t12+=occ1/2; t2+=occ1%2;
                        if (occ2>occ1) ys.put(y1+1, occ2-occ1);
                        else ys.remove(y1+1);
                    }
                } else {
                    if (occ1%2==1) {pos = false; break;}
                    t1+=occ1/2;
                }
            }
            if (!pos) {
                pw.println("NO"); continue;
            }
            for (int i=0;i<N;i+=2) {
                if (xs[i]==xs[i+1]) {
                    if (t2>0) t2--;
                    else if (t12>0) {
                        t12--; t2++;
                    } else {
                        pos = false; break;
                    }
                } else if (xs[i]+1==xs[i+1]) {
                    if (t1>0) t1--;
                    else if (t12>0) {
                        t12--; t1++;
                    } else {
                        pos = false; break;
                    }
                } else {
                    pos = false;
                    break;
                }
            }
            if (!pos) {
                pw.println("NO");
            } else {
                pw.println("YES");
            }
        }
        pw.close();
        br.close();
    }
}