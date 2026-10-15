import java.util.*;
import java.io.*;

public class Diamond {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader("diamond.in"));
        pw = new PrintWriter(new FileWriter("diamond.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long K = Long.parseLong(st.nextToken());
        long [] A = new long[N];
        for (int i=0;i<N;i++) {
            A[i] = Long.parseLong(br.readLine());
        }
        Arrays.sort(A);
        int l = 0; int r = 0;
        ArrayList<Set> Sets = new ArrayList<Set>();
        while (l<N) {
            while (r!=N && A[r]-A[l]<=K) {r++;}
            r--;
            Sets.add(new Set(r-l+1, A[l], A[r]));
            long val = A[l];
            while (l!=N && A[l]==val) {l++;}
        }
        Collections.sort(Sets);
        int one = Sets.size()-1;
        int two = one-1;
        int ans = 0;
        while (ans<2*Sets.get(one).size) {
            while (Sets.get(one).beg<=Sets.get(two).end) {two--;}
            ans = Math.max(ans, Sets.get(one).size+Sets.get(two).size);
            one--;
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
final class Set implements Comparable<Set> {
    int size;
    long beg;
    long end;
    public Set(int a, long b, long c) {
        this.size = a;
        this.beg = b;
        this.end = c;
    }
    public int compareTo(Set o) {
        if (size!=o.size) return Integer.compare(size, o.size);
        else return Long.compare(beg, o.beg);
    }
}