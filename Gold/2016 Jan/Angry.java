import java.util.*;
import java.io.*;

public class Angry {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("angry.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("angry.out"));
        int N = Integer.parseInt(br.readLine());
        TreeSet<Long> Set = new TreeSet<Long>();
        for (int i=0;i<N;i++) {
            Set.add(2*Long.parseLong(br.readLine()));
        }
        br.close();
        long rmin = 0;
        long rmax = 1000000000;
        while (rmin<rmax) {
            long rmid = (rmin + rmax)/2;
            long left = Set.first();
            long right = Set.last();
            while (left<right) {
                long mid = (right + left + 1)/2;
                if (hitLeft(Set, mid, rmid)) {
                    left = mid;
                } else {
                    right = mid-1;
                }
            }
            if (hitRight(Set, left, rmid)) {
                rmax = rmid;
            } else {
                rmin = rmid+1;
            }
        }
        pw.printf("%.1f",rmin/2.0);
        pw.close();
    }
    public static boolean hitLeft(TreeSet<Long> s, long start, long power) {
        if(s.first() < start - power) {
        long curr = start;
        long rad = power;
        while (curr!=s.first()) {
            if (rad==0) {return false;}
            long next = s.ceiling(curr-rad);
            if (next>=curr) {return false;}
            curr = next;
            rad-=2;
        }}
        return true;
    }
    public static boolean hitRight(TreeSet<Long> s, long start, long power) {
        if(s.last() > start + power) {
        long curr = start;
        long rad = power;
        while (curr!=s.last()) {
            if (rad==0) {return false;}
            long next = s.floor(curr+rad);
            if (next<=curr) {return false;}
            curr = next;
            rad-=2;
        }}
        return true;
    }
}