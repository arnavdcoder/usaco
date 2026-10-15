import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            int [] a = new int[N];
            int [] b = new int[N];
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            boolean pos = true;
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st1.nextToken());
                b[i] = Integer.parseInt(st2.nextToken());
                if (b[i]>a[i]) pos=false;
            }
            if (!pos) {
                br.readLine();
                br.readLine();
                pw.println("no");
                continue;
            }
            int M = Integer.parseInt(br.readLine());
            TreeMap<Integer, Integer> avail = new TreeMap<Integer, Integer>();
            st1 = new StringTokenizer(br.readLine());
            for (int i=0;i<M;i++) {
                int toAdd = Integer.parseInt(st1.nextToken());
                if (avail.containsKey(toAdd)) avail.put(toAdd, avail.get(toAdd)+1);
                else avail.put(toAdd, 1);
            }
            TreeSet<Integer> act = new TreeSet<Integer>();
            for (int i=0;i<N;i++) {
                int cur = b[i];
                while (act.size()>0 && act.first()<b[i]) {
                    act.pollFirst();
                }
                if (!act.contains(cur) && a[i]!=b[i]) {
                    if (avail.containsKey(cur)) {
                        if (avail.get(cur)>1) avail.put(cur, avail.get(cur)-1);
                        else avail.remove(cur);
                        act.add(cur);
                    }
                    else {
                        pos = false;
                        break;
                    }
                }
            }
            if (pos) pw.println("yEs");
            else pw.println("nO");
        }
        pw.close();
        br.close();
    }
}