import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int [] a = new int[N];
        TreeMap<Integer, Interval> map = new TreeMap<Integer, Interval>();
        ArrayList<Interval> Pref = new ArrayList<Interval>();
        ArrayList<Interval> Suf = new ArrayList<Interval>();
        st = new StringTokenizer(br.readLine());
        //Finding Min and Max Occurences of Each Number
        for (int i=0;i<N;i++) {
            a[i] = Integer.parseInt(st.nextToken());
            if (!map.containsKey(a[i])) {
                map.put(a[i], new Interval(a[i]));
                map.get(a[i]).beg = i;
            }
            map.get(a[i]).end = i;
        }
        //Finding a Prefix of Intervals that works
        Pref.add(map.firstEntry().getValue());
        boolean condition = Pref.get(Pref.size()-1).num!=map.lastKey() && map.get(map.higherKey(Pref.get(Pref.size()-1).num)).beg>Pref.get(Pref.size()-1).end;
        while (condition) {
            Pref.add(map.get(map.higherKey(Pref.get(Pref.size()-1).num)));
            condition = Pref.get(Pref.size()-1).num!=map.lastKey() && map.get(map.higherKey(Pref.get(Pref.size()-1).num)).beg>Pref.get(Pref.size()-1).end;
        }
        //Finding a Suffix of Intervals that works
        Suf.add(map.lastEntry().getValue());
        condition = Suf.get(Suf.size()-1).num!=map.firstKey() && map.get(map.lowerKey(Suf.get(Suf.size()-1).num)).end<Suf.get(Suf.size()-1).beg;
        while (condition) {
            Suf.add(map.get(map.lowerKey(Suf.get(Suf.size()-1).num)));
            condition = Suf.get(Suf.size()-1).num!=map.firstKey() && map.get(map.lowerKey(Suf.get(Suf.size()-1).num)).end<Suf.get(Suf.size()-1).beg;
        }
        //Calculating the answer
        long ans = 0;
        int ind = 0;
        //For each suffix it finds the latest prefix that works
        for (int i=Suf.size()-1;i>=0;i--) {
            ind = Math.max(ind, 0);
            while (ind<Pref.size() && Pref.get(ind).end<Suf.get(i).beg) ind++;
            ind--;
            ans+=ind+2;
        }
        //The 1 is for an empty array and the prefix.size() is for when you consider only numbers 1..x
        pw.println(ans+1+Pref.size());
        pw.close();
        br.close();
    }
    //Custom function to calculate 2^x to avoid using double - which can cause rounding errors
    public static long pow2(int x) {
        long toReturn = 1;
        for (int i=0;i<x;i++) toReturn*=2;
        return toReturn;
    }
}
//Interval Class to Store information about intervals
class Interval implements Comparable<Interval> {
    static TreeSet<Integer> elements = new TreeSet<Integer>();
    int num;
    int beg;
    int end;
    public Interval(int n) {
        num = n;
        elements.add(n);
    }
    //Constructing a new Interval except you want to change the endpoint
    public Interval(Interval i, int e) {
        num = i.num;
        beg = i.beg;
        end = e;
    }
    //Sorting Intervals by beginning index
    public int compareTo(Interval i) {
        return Integer.compare(beg, i.beg);
    }
    //For printing/debugging purposes
    public String toString() {
        return "Number: " + num + " | " + beg + " - " + end;
    }
}