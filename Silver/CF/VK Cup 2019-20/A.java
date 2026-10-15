import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw =new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st1, st2;
        st1 = new StringTokenizer(br.readLine());
        st2 = new StringTokenizer(br.readLine());
        //TreeMap<Integer, Integer> map = new TreeMap<Integer, Integer>();
        long ans = 0;
        PriorityQueue<Tac> q = new PriorityQueue<Tac>();
        Cat[] C = new Cat[N];
        for (int i=0;i<N;i++) {
            int a =  Integer.parseInt(st1.nextToken());
            int t =  Integer.parseInt(st2.nextToken());
            C[i]=new Cat(a, t);
        }
        Arrays.sort(C);
        int counter = 0;
        int last = 0;
        int val = 0;
        while (counter<N) {
            Cat x = C[counter];
            while (!q.isEmpty() && val<x.a-1) {
                Tac p = q.poll();
                ans+=(long)(++val-p.a)*p.t;
            }
            //pw.println(x.a + " " + x.t);
            while (counter<N && C[counter].a==x.a) {
                q.add(new Tac(C[counter]));
                counter++;
            }
            Tac p = q.poll();
            ans+=(long)(x.a-p.a)*p.t;
            val = x.a;
            last = Math.max(last, x.a);
        }
        while (!q.isEmpty()) {
            Tac p = q.poll();
            last++;
            ans+=(long)(last-p.a)*p.t;
        }
        //pw.println();
        pw.println(ans);
        pw.close();
        br.close();
    }
}
class Cat implements Comparable<Cat> {
    int a;
    int t;
    public Cat(int a, int t) {
        this.a = a;
        this.t = t;
    }
    @Override
    public int compareTo(Cat o) {
        if (a!=o.a) return Integer.compare(a, o.a);
        else return Integer.compare(o.t, t);
    }
}
class Tac implements Comparable<Tac> {
    int a;
    int t;
    public Tac(Cat c) {
        this.a = c.a;
        this.t = c.t;
    }
    @Override
    public int compareTo(Tac o) {
        if (t!=o.t) return Integer.compare(o.t, t);
        else return Integer.compare(a, o.a);
    }
}