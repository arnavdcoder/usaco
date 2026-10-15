import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st1.nextToken());
        int M = Integer.parseInt(st1.nextToken());
        st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        ArrayList<Weapon> Weapons = new ArrayList<Weapon>();
        int lowest_use = Integer.MAX_VALUE;
        for (int i=0;i<N;i++) {
            Weapons.add(new Weapon(Integer.parseInt(st1.nextToken()), Integer.parseInt(st2.nextToken())));
            lowest_use = Math.min(Weapons.get(i).use, lowest_use);
        }
        Collections.sort(Weapons);
        long [] Metal = new long [M];
        st1 = new StringTokenizer(br.readLine());
        for (int i=0;i<M;i++) {
            Metal[i] = Long.parseLong(st1.nextToken());
        }
        long ans = 0;
        for (long metal : Metal) {
            long m = metal;
            for (int i=0;i<N;i++) {
                long times = (long) Math.max(0, Math.ceil((double)(m+1-Weapons.get(i).use)/(Weapons.get(i).dif)));
                //pw.println(Weapons.get(i).use + " " + Weapons.get(i).get);
                //pw.println(Math.ceil((double)(m+1-Weapons.get(i).use)/(Weapons.get(i).dif)));
                ans+=times;
                m-=times*Weapons.get(i).dif;
                if (m<lowest_use) {break;}
                //pw.println(metal + " " + m);
            }    
        }
        ans*=2;
        pw.println(ans);
        pw.close();
    }
}
final class Weapon implements Comparable<Weapon> {
    int use;
    int get;
    int dif;
    public Weapon(int a, int b) {
        this.use = a;
        this.get = b;
        this.dif = a - b;
    }
    public int compareTo(Weapon o) {
        if (dif != o.dif) return Integer.compare(dif, o.dif);
        else return Integer.compare(use, o.use);
    }
}