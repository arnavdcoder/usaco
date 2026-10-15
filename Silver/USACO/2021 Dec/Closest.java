import java.util.*;
import java.io.*;

public class Closest {
    public static void main(String[] args) throws IOException {
        //tcg();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("closest.in"));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int K = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        ArrayList<Long> nhoj = new ArrayList<>();
        ArrayList<Long> john = new ArrayList<>();
        Patch [] p = new Patch[K];
        for (int i=0;i<K;i++) {
            st = new StringTokenizer(br.readLine());
            p[i] = new Patch(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken()));
        }
        for (int i=0;i<M;i++) nhoj.add(Long.parseLong(br.readLine()));
        br.close();
        Collections.sort(nhoj);
        Arrays.sort(p);
        //beg interval
        long begVal = 0;
        int ind = 0;
        while (ind<K && p[ind].pos<nhoj.get(0)) begVal+=p[ind++].taste;
        john.add(begVal);
        //intervals
        for (int i=0;i<nhoj.size()-1;i++) {
            long beg = nhoj.get(i);
            long end = nhoj.get(i+1);
            long total = 0;
            long max1 = 0;
            int ogInd = ind;
            while (ind<K && p[ind].pos<nhoj.get(i+1)) total+=p[ind++].taste;
            if (total==0) continue;
            int leftpatch = ogInd;
            int rightpatch = leftpatch;
            long curVal = 0;
            while (rightpatch<ind) {
                while (rightpatch<ind && (p[rightpatch].pos-p[leftpatch].pos)*2<end-beg) {
                    curVal+=p[rightpatch++].taste;
                }
                max1 = Math.max(max1, curVal);
                if (rightpatch==ind) break;
                while ((p[rightpatch].pos-p[leftpatch].pos)*2>=end-beg) 
                    curVal-=p[leftpatch++].taste;
            }
            john.add(max1);
            john.add(total-max1);
        }
        //end interval
        long endVal = 0;
        while (ind<K) endVal+=p[ind++].taste;
        john.add(endVal);
        Collections.sort(john);
        long ans = 0;
        for (int i=0;i<N;i++) ans+=john.get(john.size()-1-i);
        pw.println(ans);
        pw.close();
    }
    public static void tcg() {
        int K = random(4, 7);
        int M = random(4, 6);
        int N = random(1, 3);
        System.out.println(K + " " + M + " " + N);
        TreeSet<Integer> set = new TreeSet<>();
        while (set.size()<K) set.add(random(1, 20));
        for (int x : set) {
            System.out.println(x + " " + random(1, 10));
        }
        TreeSet<Integer> set2 = new TreeSet<>();
        while (set2.size()<M) {
            int x = random(1, 20);
            while (set.contains(x)) x = random(1, 20);
            set2.add(x);
        }
        while (!set2.isEmpty()) {
            System.out.println(set2.pollFirst());
        }
    }
    public static int random(int a, int b) {
        return (int)(Math.random()*(b-a+1))+a;
    }
}
class Patch implements Comparable<Patch> {
    long pos;
    long taste;
    public Patch(long p, long t) {
        pos = p;
        taste = t;
    }
    public int compareTo(Patch p) {
        return Long.compare(pos, p.pos);
    }
}