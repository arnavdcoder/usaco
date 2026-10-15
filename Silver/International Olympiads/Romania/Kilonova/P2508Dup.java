import java.util.*;
import java.io.*;
//Statement: https://github.com/stefdasca/statement-translator/blob/main/Kilonova/2500-2599/Processed_2508.md
//Submission: https://kilonova.ro/problems/2508
public class P2508Dup {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("nestmate.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("nestmate.out"));
        int T = Integer.parseInt(br.readLine());
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<Integer, ArrayList<Integer>>();
        int [] x, y, z;
        int N, a, b, steps;
        StringTokenizer st;
        HashMap<Integer, Integer> step = new HashMap<Integer, Integer>();
        HashSet<Integer> v = new HashSet<>();
        Queue<Integer> q = new LinkedList<Integer>();
        for (int u=0;u<T;u++) {
            map.clear();
            N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            a = Integer.parseInt(st.nextToken())-1;
            b = Integer.parseInt(st.nextToken())-1;
            x = new int[N];
            y = new int[N];
            z = new int[N];
            step.clear();
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                x[i] = Integer.parseInt(st.nextToken());
                y[i] = Integer.parseInt(st.nextToken());
                z[i] = Integer.parseInt(st.nextToken());
                if (!map.containsKey(x[i])) {
                    map.put(x[i], new ArrayList<>());
                    map.get(x[i]).add(i);
                } else {
                    map.get(x[i]).add(i);
                }
                if (!map.containsKey(y[i])) {
                    map.put(y[i], new ArrayList<>());
                    map.get(y[i]).add(i);
                } else {
                    map.get(y[i]).add(i);
                }
                if (!map.containsKey(z[i])) {
                    map.put(z[i], new ArrayList<>());
                    map.get(z[i]).add(i);
                } else {
                    map.get(z[i]).add(i);
                }
            }
            v.clear();
            q.clear();
            q.add(a);
            steps = 0;
            v.add(a);
            step.put(a, 0);
            boolean pos = false;
            while (q.size()>0) {
                int curr = q.poll();
                if (curr==b) {
                    pos = true;
                    break;
                }
                for (int i : map.get(x[curr])) {
                    if (!v.contains(i)) {
                        q.add(i);
                        v.add(i);
                        step.put(i, step.get(curr)+1);
                    }
                }
                for (int i : map.get(y[curr])) {
                    if (!v.contains(i)) {
                        q.add(i);
                        v.add(i);
                        step.put(i, step.get(curr)+1);
                    }
                }
                for (int i : map.get(z[curr])) {
                    if (!v.contains(i)) {
                        q.add(i);
                        v.add(i);
                        step.put(i, step.get(curr)+1);
                    }
                }
            }
            if (pos) pw.println(steps);
            else pw.println(-1);
        }
        pw.close();
        br.close();
    }
}