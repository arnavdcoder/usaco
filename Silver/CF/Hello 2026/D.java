import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        while (T-->0) {
            System.out.println(T);
            int N = Integer.parseInt(br.readLine());
            List<Integer>[] adj = new ArrayList[N];
            for (int i=0;i<N;i++) adj[i] = new ArrayList<>();
            int [] dist = new int[N];
            for (int i=1;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;
                adj[a].add(b);
                adj[b].add(a);
            }
            int [] par = new int[N];
            int [] dcnt = new int[N];
            int [] group = new int[N];
            dcnt[0] = 1;
            ArrayDeque<Integer> bfs = new ArrayDeque<>();
            ArrayList<ArrayList<Pair>> layers = new ArrayList<>();
            layers.add(new ArrayList<>());
            layers.get(0).add(new Pair(0, 0));
            bfs.add(0);
            par[0] = -1;
            group[0] = 0;
            int curdist = 0;
            while (!bfs.isEmpty()) {
                int cur = bfs.poll();
                if (dist[cur]>curdist && curdist==0) {
                    layers.add(new ArrayList<>());
                    curdist = dist[cur];
                } else if (dist[cur]>curdist) {
                    TreeSet<Integer> groups = new TreeSet<>();
                    int fstgrp = layers.getLast().getFirst().group;
                    for (int i=1;i<layers.getLast().size();i++) {
                        Pair prev = layers.getLast().get(i-1);
                        Pair curp = layers.getLast().get(i);
                        group[prev.node] = prev.group = curp.group;
                        groups.add(prev.group);
                    }
                    group[layers.getLast().getLast().node] = layers.getLast().getLast().group = fstgrp;
                    groups.add(fstgrp);
                    int inc = 0;
                    for (int i=0;i<layers.getLast().size();i++) {
                        Pair curp = layers.getLast().get(i);
                        if (group[par[curp.node]]==curp.group) {
                            while (groups.contains(inc)) inc++;
                            group[curp.node] = curp.group = inc++;
                        }
                    }
                    layers.add(new ArrayList<>());
                    curdist = dist[cur];
                }
                for (int child : adj[cur]) {
                    if (child==par[cur]) continue;
                    par[child] = cur;
                    dist[child] = dist[cur]+1;
                    dcnt[dist[child]]++;
                    bfs.add(child);
                    layers.get(layers.size()-1).add(new Pair(child, group[cur]));
                }
            }
            int ans = 0;
            for (int i=0;i<N;i++) {
                ans = Math.max(ans, Math.max(dcnt[i], adj[i].size()+(i==0?1:0)));
            }
            pw.println(ans);
            Group [] g = new Group[ans];
            for (int i=0;i<ans;i++) g[i] = new Group();
            for (int i=0;i<N;i++) {
                g[group[i]].add(i+1);
            }
            for (Group grp : g) pw.println(grp);
        }
        pw.close();
        br.close();
    }
    static class Group {
        ArrayList<Integer> elements;
        public Group() {
            elements = new ArrayList<>();
        }
        public void add(int v) {
            elements.add(v);
        }
        public String toString() {
            StringBuilder ret = new StringBuilder();
            ret.append(elements.size());
            for (int ele : elements)
                ret.append(" "+ele);
            return ret.toString();
        }
    }
    static class Pair {
        int node, group;
        public Pair(int n, int g) {
            node = n;
            group = g;
        }
    }
}