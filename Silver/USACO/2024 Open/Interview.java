import java.util.*;
import java.io.*;
import java.math.*;

public class Interview {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        PriorityQueue<Cow> pq = new PriorityQueue<Cow>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        BigInteger [] Arr = new BigInteger[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            Arr[i] = new BigInteger(st.nextToken());
        }
        int index = 0;
        BigInteger time = new BigInteger("0");
        ArrayList<Integer> Farmers = new ArrayList<Integer>();
        HashSet<HashSet<Integer>> PGs = new HashSet<HashSet<Integer>>();
        for (int i=0;i<K;i++) {Farmers.add(i);}
        int farmer = 0;
        while (index<N) {
            while (pq.size()<K && index<N && Farmers.size()>0) {
                pq.add(new Cow(Arr[index].add(time), Farmers.get(0)));
                Farmers.remove(Farmers.get(0));
                index++;
            }
            if (index==N && pq.size()<K) {break;}
            /* System.out.println("Time: " + time);
            for (Cow element : pq) {System.out.print(element.t + "/" + element.f + " ");}
            System.out.println(); */
            Cow C = pq.poll();
            time = C.t;
            farmer = C.f;
            Farmers.add(farmer);
            HashSet<Integer> toAdd = new HashSet<Integer>();
            toAdd.add(farmer);
            while (pq.peek()!=null && pq.peek().t.equals(time)) {
                Farmers.add(pq.peek().f);
                toAdd.add(pq.peek().f);
                pq.poll();
            }
            /* System.out.println("Time: " + time);
            for (Cow element : pq) {System.out.print(element.t + "/" + element.f + " ");}
            System.out.println(); */
            if (toAdd.size()>1) {PGs.add(toAdd);}
            //System.out.println("toAdd: " + toAdd);
        }
        //System.out.println(index);
        HashSet<Integer> Ones = new HashSet<Integer>();
        Ones.add(farmer);
        finish(farmer, Ones, PGs);
        String S = "";
        for (int i=0;i<K;i++) {
            if (Ones.contains(i)) {S+="1";}
            else {S+="0";}
        }
        pw.println(time);
        pw.println(S);
        pw.close();
        br.close();
    }
    public static void finish(int num, HashSet<Integer> Ones, HashSet<HashSet<Integer>> PGs) {
        HashSet<Integer> toRun = new HashSet<Integer>();
        HashSet<HashSet<Integer>> toRemove = new HashSet<HashSet<Integer>>();
        for (HashSet<Integer> H : PGs) {
            if (H.contains(num)) {
                toRun.addAll(H);
                toRemove.add(H);
            }
        }
        PGs.removeAll(toRemove);
        Ones.addAll(toRun);
        for (int x : toRun) {finish(x, Ones, PGs);}
    }
}
final class Cow  implements Comparable<Cow> {
    BigInteger t;
    int f;
    public Cow(BigInteger l, int _f) {
        this.t = l;
        this.f = _f;
    }
    public int compareTo(Cow o) {
        return t.compareTo(o.t);
    }
}