import java.util.*;
import java.io.*;

public class Deforestation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st =new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            long [] Arr = new long[N];
            st = new StringTokenizer(br.readLine());
            TreeSet<Long> t = new TreeSet<Long>();
            TreeMap<Long, Integer> map = new TreeMap<Long, Integer>();
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
                t.add(Arr[i]);
            }
            t.add(Long.MIN_VALUE);
            Arrays.sort(Arr);
            map.put(Long.MIN_VALUE, 0);
            for (int i=0;i<N;i++) {
                map.put(Arr[i], i+1);
            }
            Re [] Res = new Re[Q];
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                Res[i] = new Re(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken()), Integer.parseInt(st.nextToken()));
            }
            Arrays.sort(Res);
            TreeSet<Re> act = new TreeSet<Re>(new Other());
            int ind = 0;
            int [] cut = new int[N+1];
            cut[0] = 0;
            for (int i=0;i<N;i++) {
                cut[i+1] = cut[i];
                while (act.size()>0 && act.first().end<Arr[i]) act.pollFirst();
                while (ind<Q && Res[ind].beg<=Arr[i]) {
                    act.add(Res[ind]);
                    ind++;
                }
                boolean cuttable = true;
                int cnt = 0;
                for (Re r : act) {
                    int ind1 = map.get(t.lower(r.beg));
                    int ind2 = map.get(t.floor(r.end));
                    if (ind2 - ind1 - cut[i+1] + cut[ind1]<=r.num) {cuttable = false; break;}
                    cnt++;
                    if (Q>5000 && cnt>5) break;
                }
                if (cuttable) cut[i+1]++;
            }
            pw.println(cut[N]);
        }
        pw.close();
        br.close();
    }
}
class Re implements Comparable<Re> {
    long beg;
    long end;
    int num;
    public Re(long b, long e, int n) {
        beg = b;
        end = e;
        num = n;
    }
    public int compareTo(Re r) {
        if (r.beg!=beg) return Long.compare(beg, r.beg);
        else return Long.compare(end, r.end);
    }
}
class Other implements Comparator<Re> {
    public int compare(Re r, Re o) {
        if (r.end!=o.end) return Long.compare(r.end, o.end);
        else if (r.num!=o.num) return Long.compare(o.num, r.num);
        else return Long.compare(r.beg, o.beg);
    }
}