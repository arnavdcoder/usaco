import java.util.*;
import java.io.*;

public class Skibidusslay {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Node [] arr = new Node[N];
            boolean [] majority = new boolean[N];
            for (int i=0;i<N;i++) {
                arr[i] = new Node(i, st.nextToken());
            }
            for (int i=0;i<N-1;i++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                arr[a].add(b);
                arr[b].add(a);
            }
            for (int i=0;i<N;i++) {
                for (int x : arr[i].adj) {
                    arr[i].adjvals.add(arr[x].val);
                }
            }
            for (int i=0;i<N;i++) {
                if (majority[arr[i].val]) continue;
                if (arr[i].adjvals.contains(arr[i].val)) {
                    majority[arr[i].val] = true;
                    continue;
                }
                for (int neighbor : arr[i].adj) {
                    if (arr[neighbor].adjvals.getFreq(arr[i].val)>1) {
                        majority[arr[i].val] = true;
                        break;
                    }
                }
            }
            StringBuilder ans = new StringBuilder();
            for (boolean b : majority) {
                ans.append(b?1:0);
            }
            pw.println(ans);
        }
        pw.close();
    }
    static class Node {
        int id;
        int val;
        boolean exists;
        TreeSet<Integer> adj;
        Multiset<Integer> adjvals;
        public Node(int i, String v) {
            id = i;
            val = Integer.parseInt(v)-1;
            adj = new TreeSet<>();
            adjvals = new Multiset<>();
        }
        public void add(int x) {
            adj.add(x);
        }
    }
    static class Multiset<T> {
        TreeMap<T, Integer> map;
        int fullSize;
        public Multiset() {
            map = new TreeMap<>();
            fullSize = 0;
        }
        public Multiset(TreeMap<T, Integer> og) {
            map = (TreeMap<T, Integer>)og.clone();
        }
        public Multiset(Comparator<T> comp) {
            map = new TreeMap<>(comp);
            fullSize = 0;
        }
        public Multiset<T> clone() {
            Multiset<T> m = new Multiset<>(map);
            m.setFullSize(fullSize);
            return m;
        }
        public int size() {
            return map.size();
        }
        public void clear() {
            map.clear();
            fullSize = 0;
        }
        public void add(T element) {
            if (map.containsKey(element)) map.put(element, map.get(element)+1);
            else map.put(element, 1);
            fullSize++;
        }
        public void remove(T element) {
            if (map.get(element)>1) map.put(element, map.get(element)-1);
            else map.remove(element);
            fullSize--;
        }
        public int getFreq(T element) {
            return map.get(element);
        }
        public T floor(T element) {
            return map.floorKey(element);
        }
        public T lower(T element) {
            return map.lowerKey(element);
        }
        public T higher(T element) {
            return map.higherKey(element);
        }
        public T ceil(T element) {
            return map.ceilingKey(element);
        }
        public Set<T> keys() {
            return map.keySet();
        }
        public int fullSize() {
            return fullSize;
        }
        public void setFullSize(int f) {
            fullSize = f;
        }
        public boolean contains(int val) {
            return map.containsKey(val);
        }
    }
}