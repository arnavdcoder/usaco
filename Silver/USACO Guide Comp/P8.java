import java.util.*;
import java.io.*;

public class P8 {
    static TreeSet<Integer> primes = new TreeSet<>();
    public static void main(String[] args) throws IOException {
        primes.add(2);
        for (int i=3;i<3e5;i++) {
            boolean isPrime = true;
            for (int x : primes) {
                if (i%x==0) {
                    isPrime = false;
                    break;
                } else if (x>Math.sqrt(i)) break;
            }
            if (isPrime) primes.add(i);
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            int [] a = new int[N];
            st = new StringTokenizer(br.readLine());
            ArrayList<TreeSet<Integer>> groups = new ArrayList<>();
            TreeSet<Integer> oneNum = new TreeSet<>();
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
                boolean added = false;
                for (int j=0;j<groups.size();j++) {
                    boolean toAdd = false;
                    for (int x : groups.get(j)) {
                        if (a[i]%x==0) {
                            toAdd = true;
                            break;
                        }
                    }
                    if (toAdd) {
                        oneNum.remove(j);
                        groups.get(j).addAll(factors(a[i]));
                        added =true;
                        break;
                    }
                }
                if (!added) {
                    groups.add(new TreeSet<Integer>());
                    groups.get(groups.size()-1).addAll(factors(a[i]));
                    oneNum.add(groups.size()-1);
                }
            }
            int ans = groups.size();
            for (int x : oneNum) {
                TreeSet<Integer> set = groups.get(x);
                boolean getOut = true;
                for (int i=0;i<groups.size();i++) {
                    if (i==x) continue;
                    boolean party = false;
                    for (int factor : set) {
                        if (groups.get(i).contains(factor)) {
                            party = true;
                            break;
                        }
                    }
                    if (party) {
                        ans--;
                        getOut = true;
                        break;
                    }
                }
                if (getOut) {
                    break;
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static TreeSet<Integer> factors(int x) {
        TreeSet<Integer> toReturn = new TreeSet<>();
        for (int prime : primes) {
            if (x%prime==0) toReturn.add(prime);
            if (prime>x) break;
        }
        if (x==1) toReturn.add(1);
        return toReturn;
    }
}