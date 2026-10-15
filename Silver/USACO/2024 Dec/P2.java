import java.util.*;
import java.io.*;

public class P2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [] tree;
        Ev [] e;
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            tree = new int[N];
            e = new Ev[N+2*K];
            for (int i=0;i<N;i++) {
                tree[i] = Integer.parseInt(st.nextToken());
                e[i] = new Ev(1, tree[i], -1, tree[i]);
            }
            Arrays.sort(tree);
            int currInd = N;
            for (int i=0;i<K;i++) {
                st = new StringTokenizer(br.readLine());
                int l = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());
                int num = Integer.parseInt(st.nextToken());
                int maxrem = upperBound(tree, r) - lowerBound(tree, l) - num;
                e[currInd] = new Ev(0, l, maxrem, r);
                e[currInd+1] = new Ev(2, r, maxrem, l);
                currInd+=2;
            }
            Arrays.sort(e);
            //for (Ev x : e) {pw.println(x.toString());}
            TreeMap<Integer, Integer> s = new TreeMap<Integer, Integer>();
            TreeMap<Integer, Integer> map = new TreeMap<Integer, Integer>();
            TreeMap<Integer, Integer> find = new TreeMap<Integer, Integer>();
            int cnt = 0;
            map.put((int)-10e9-5, 0);
            s.put(2*N, 1);
            for (Ev x : e) {
                if (x.t==1) {
                    if (s.firstKey()>cnt) {
                        cnt++;
                        map.put(x.ind, cnt);
                    }
                } else if (x.t==0) {
                    int toPut = cnt+x.num;
                    find.put(x.ind, cnt);
                    if (s.containsKey(toPut)) s.put(toPut, s.get(toPut)+1);
                    else s.put(toPut, 1);
                } else {
                    int num = find.get(x.oind)+x.num;
                    if (s.get(num)>1) s.put(num, s.get(num)-1);
                    else s.remove(num);
                }
            }
            pw.println(cnt);
        }
        pw.close();
        br.close();
    }

    private static int lowerBound(int[] arr, int key) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private static int upperBound(int[] arr, int key) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid] <= key) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
class Ev implements Comparable<Ev> {
    int t;
    int ind;
    int num;
    int oind;
    public Ev(int t, int ind, int num, int oind) {
        this.t = t;
        this.ind = ind;
        this.num = num;
        this.oind = oind;
    }
    public int compareTo(Ev e) {
        if (ind!=e.ind) return Integer.compare(ind, e.ind);
        else return Integer.compare(t, e.t);
    }
    public boolean equals(Ev e) {
        return ind==e.ind && oind==e.oind;
    }
    public String toString() {
        return "Index: " + ind + " | Type: " + t + " | Max Remove: " + num + " Corresponding Index: " + oind;
    }
}