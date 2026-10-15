import java.util.*;
import java.io.*;

public class Rectpas {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        TreeMap<Integer, Integer> x, y;
        x = new TreeMap<>();
        y = new TreeMap<>();
        Point [] space = new Point[N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            x.put(x1, 0);
            y.put(y1, 0);
            space[i] = new Point(x1, y1);
        }
        int def = 1;
        int val = def;
        for (int key : x.keySet()) {
            x.put(key, val++);
        }
        val = def;
        for (int key : y.keySet()) {
            y.put(key, val++);
        }
        Arrays.sort(space, new X());
        int [][] grid = new int[N+1][N+1];
        for (Point p : space) {
            p.reassign(x, y);
            grid[p.x][p.y]++;
        }
        //for (int [] a : grid) pw.println(Arrays.toString(a));
        for (int i=1;i<N+1;i++) {
            for (int j=1;j<N+1;j++) {
                grid[i][j]+=grid[i-1][j]+grid[i][j-1]-grid[i-1][j-1];
            }
        }
        long ans = N+1;
        for (int left=0;left<N;left++) {
            for (int right=left+1;right<N;right++) {
                Point botr = new Point(space[right].x, Math.max(space[left].y, space[right].y));
                Point topl = new Point(space[left].x, Math.min(space[left].y, space[right].y));
                //pw.println(topl+"\n"+botr+"\n");
                int inside = grid[botr.x][botr.y]-grid[topl.x-1][botr.y]-grid[botr.x][topl.y-1]+grid[topl.x-1][topl.y-1];
                int above = grid[botr.x][botr.y]-grid[topl.x-1][botr.y]-grid[botr.x][0]+grid[topl.x-1][0];
                above-=inside;
                int below = grid[botr.x][N]-grid[topl.x-1][N]-grid[botr.x][topl.y-1]+grid[topl.x-1][topl.y-1];
                below-=inside;
                ans+=(long)(above+1)*(below+1);
            }
        }
        pw.println(ans);
        pw.close();
    }
    public static int max(int a, int b) {return Math.max(a, b);}
    public static int comparey(Point a, Point b) {
        if (a.y!=b.y)
            return Integer.compare(a.y, b.y);
        return Integer.compare(a.x, b.x);
    }
    static class Point {
        int x, y;
        public Point(int a, int b) {
            x = a;
            y = b;
        }
        public void reassign(TreeMap<Integer, Integer> x, TreeMap<Integer, Integer> y) {
            this.x = x.get(this.x);
            this.y = y.get(this.y);
        }
        public String toString() {
            return x+" "+y;
        }
    }
    static class Y implements Comparator<Point> {
        public int compare(Point a, Point b) {
            if (a.y!=b.y)
                return Integer.compare(a.y, b.y);
            return Integer.compare(a.x, b.x);
        }
    }
    static class X implements Comparator<Point> {
        public int compare(Point a, Point b) {
            if (a.x!=b.x)
                return Integer.compare(a.x, b.x);
            return Integer.compare(a.y, b.y);
        }
    }
}