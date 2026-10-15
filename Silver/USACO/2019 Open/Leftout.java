import java.util.*;
import java.io.*;

public class Leftout {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        br = new BufferedReader(new FileReader("leftout.in"));
        pw = new PrintWriter(new FileWriter("leftout.out"));
        int N = Integer.parseInt(br.readLine());
        int [][] grid = new int[N][N];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) grid[i][j] = S.charAt(j)=='L' ? 0 : 1;
        }
        br.close();
        ArrayList<Sq> squares = new ArrayList<>();
        for (int i=0;i<N-1;i++) {
            for (int j=0;j<N-1;j++) {
                int num0 = 0;
                for (int x = i;x<i+2;x++) {
                    for (int y=j;y<j+2;y++) {
                        if (grid[x][y]==0) num0++;
                    }
                }
                if (num0%2==1) squares.add(new Sq(i, j));
            }
        }
        if (squares.size()==0) {
            pw.println(-1);
            pw.close();
            return;
        }
        Sq first = squares.get(0);
        ArrayList<Sq> points = new ArrayList<>();
        points.add(new Sq(first.x, first.y));
        points.add(new Sq(first.x+1, first.y));
        points.add(new Sq(first.x, first.y+1));
        points.add(new Sq(first.x+1, first.y+1));
        for (int i=1;i<squares.size();i++) {
            Sq sq = squares.get(i);
            for (int j=0;j<points.size();j++) {
                Sq p = points.get(j);
                boolean keep = false;
                keep|=p.equals(new Sq(sq.x, sq.y));
                keep|=p.equals(new Sq(sq.x+1, sq.y));
                keep|=p.equals(new Sq(sq.x, sq.y+1));
                keep|=p.equals(new Sq(sq.x+1, sq.y+1));
                if (!keep) {
                    points.remove(j--);
                }
            }
        }
        if (points.size()==0) {
            pw.println(-1);
            pw.close();
            return;
        }
        Collections.sort(points);
        pw.println((points.get(0).x+1)+" "+(points.get(0).y+1));
        pw.close();
    }
    static class Sq implements Comparable<Sq> {
        int x, y;
        public Sq(int a, int b) {
            x = a;
            y = b;
        }
        public boolean equals(Sq s) {
            return x==s.x && y==s.y;
        }
        public int compareTo(Sq s) {
            if (x!=s.x) return Integer.compare(x, s.x);
            return Integer.compare(y, s.y);
        }
    }
}