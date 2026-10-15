import java.util.*;
import java.io.*;
//Statement: https://github.com/stefdasca/statement-translator/blob/main/Kilonova/2500-2599/Processed_2508.md
//Submission: https://kilonova.ro/problems/2508
public class P2508 {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("nestemate.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("nestemate.out"));
        int T = Integer.parseInt(br.readLine());
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<Integer, ArrayList<Integer>>();
        Gem [] G;
        int N, a, b;
        StringTokenizer st;
        Queue<Integer> q = new LinkedList<Integer>();
        for (int u=0;u<T;u++) {
            map.clear();
            N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            a = Integer.parseInt(st.nextToken())-1;
            b = Integer.parseInt(st.nextToken())-1;
            G = new Gem[N];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                G[i] = new Gem(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
                if (!map.containsKey(G[i].x)) {
                    map.put(G[i].x, new ArrayList<>());
                    map.get(G[i].x).add(i);
                } else {
                    map.get(G[i].x).add(i);
                }
                if (!map.containsKey(G[i].y)) {
                    map.put(G[i].y, new ArrayList<>());
                    map.get(G[i].y).add(i);
                } else {
                    map.get(G[i].y).add(i);
                }
                if (!map.containsKey(G[i].z)) {
                    map.put(G[i].z, new ArrayList<>());
                    map.get(G[i].z).add(i);
                } else {
                    map.get(G[i].z).add(i);
                }
            }
            q.clear();
            q.add(a);
            G[a].v = true;
            G[a].step = 0;
            boolean pos = false;
            while (q.size()>0) {
                int curr = q.poll();
                if (curr==b) {
                    pos = true;
                    break;
                }
                if (map.containsKey(G[curr].x)) {
                    for (int i : map.get(G[curr].x)) {
                        if (!G[i].v) {
                            q.add(i);
                            G[i].v = true;
                            G[i].step = G[curr].step+1;
                        }
                    }
                    map.remove(G[curr].x);
                }
                if (map.containsKey(G[curr].y)) {
                    for (int i : map.get(G[curr].y)) {
                        if (!G[i].v) {
                            q.add(i);
                            G[i].v = true;
                            G[i].step = G[curr].step+1;
                        }
                    }
                    map.remove(G[curr].y);
                }
                if (map.containsKey(G[curr].z)) {
                    for (int i : map.get(G[curr].z)) {
                        if (!G[i].v) {
                            q.add(i);
                            G[i].v = true;
                            G[i].step = G[curr].step+1;
                        }
                    }
                    map.remove(G[curr].z);
                }
            }
            if (pos) pw.println(G[b].step);
            else pw.println(-1);
        }
        pw.close();
        br.close();
    }
}
class Gem {
    int x, y, z, step;
    boolean v;
    public Gem(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.v = false;
        this.step = 0;   
    }
}