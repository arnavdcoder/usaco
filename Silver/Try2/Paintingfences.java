import java.util.*;
import java.io.*;

public class Paintingfences {
    static class Post {
        int id, v, h;
        long x, y;
        int step1, step2;
        public Post(int id, String x, String y) {
            this.x = Long.parseLong(x);
            this.y = Long.parseLong(y);
            this.id = id;
        }
    }
    static class Path {
        Point start, end;
        public Path(String a, String b, String c, String d) {
            start = new Point(a, b);
            end = new Point(c, d);
        }
    }
    static class Point {
        long x, y;
        int f1, f2;
        public Point(String a, String b) {
            x = Long.parseLong(a);
            y = Long.parseLong(b);
            f1 = f2 = -1;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        Post[] posts = new Post[P];
        for (int i=0;i<P;i++) {
            st = new StringTokenizer(br.readLine());
            posts[i] = new Post(i, st.nextToken(), st.nextToken());
        }
        Path[] paths = new Path[N];
        Point[] points = new Point[2*N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            paths[i] = new Path(st.nextToken(), st.nextToken(), 
                st.nextToken(), st.nextToken());
            points[2*i] = paths[i].start;
            points[2*i+1] = paths[i].end;
        }
        int ind = 0;
        Arrays.sort(points, (p1, p2)->{
            if (p1.x!=p2.x)
                return Long.compare(p1.x, p2.x);
            else
                return Long.compare(p1.y, p2.y);
        });
        Arrays.sort(posts, (p1, p2)->{
            if (p1.x!=p2.x)
                return Long.compare(p1.x, p2.x);
            else
                return Long.compare(p1.y, p2.y);
        });
        for (int i=0;i<P;i+=2) {
            posts[i].v = posts[i+1].id;
            posts[i+1].v = posts[i].id;
            while (ind<2*N && points[ind].x<posts[i].x) ind++;
            while (ind<2*N && points[ind].x==posts[i].x && 
                points[ind].y<posts[i].y) ind++;
            while (ind<2*N && points[ind].y<=posts[i+1].y
                && points[ind].x==posts[i].x) {
                if (points[ind].y==posts[i].y) {
                    points[ind].f1 = posts[i].id;
                } else if (points[ind].y==posts[i+1].y) {
                    points[ind].f1 = posts[i+1].id;
                } else {
                    points[ind].f1 = posts[i].id;
                    points[ind].f2 = posts[i+1].id;
                }
                ind++;
            }
        }
        Arrays.sort(points, (p1, p2)->{
            if (p1.y!=p2.y)
                return Long.compare(p1.y, p2.y);
            else
                return Long.compare(p1.x, p2.x);
        });
        Arrays.sort(posts, (p1, p2)->{
            if (p1.y!=p2.y)
                return Long.compare(p1.y, p2.y);
            else
                return Long.compare(p1.x, p2.x);
        });
        ind = 0;
        for (int i=0;i<P;i+=2) {
            posts[i].h = posts[i+1].id;
            posts[i+1].h = posts[i].id;
            while (ind<2*N && points[ind].y<posts[i].y) ind++;
            while (ind<2*N && points[ind].y==posts[i].y && 
                points[ind].x<posts[i].x) ind++;
            while (ind<2*N && points[ind].x<=posts[i+1].x
                && points[ind].y==posts[i].y) {
                if (points[ind].f1!=-1) {
                    ind++;
                    continue;
                }
                if (points[ind].x==posts[i].x) {
                    points[ind].f1 = posts[i].id;
                } else if (points[ind].x==posts[i+1].x) {
                    points[ind].f1 = posts[i+1].id;
                } else {
                    points[ind].f1 = posts[i].id;
                    points[ind].f2 = posts[i+1].id;
                }
                ind++;
            }
        }
        Arrays.sort(posts, (p1, p2)->{
            return Integer.compare(p1.id, p2.id);
        });
        long [] prefix1 = new long[P+1];
        long [] prefix2 = new long[P+1];
        int pos2, pos1 = pos2 = 0;
        boolean v1 = true;
        boolean v2 = false;
        for (int i=1;i<P+1;i++) {
            if (v1) {
                pos1 = posts[pos1].v;
                prefix1[i] = prefix1[i-1]+
                    Math.abs(posts[pos1].y-posts[posts[pos1].v].y);
            } else {
                pos1 = posts[pos1].h;
                prefix1[i] = prefix1[i-1]+
                    Math.abs(posts[pos1].x-posts[posts[pos1].h].x);
            } if (v2) {
                pos2 = posts[pos2].v;
                prefix2[i] = prefix2[i-1]+
                    Math.abs(posts[pos2].y-posts[posts[pos2].v].y);
            } else {
                pos2 = posts[pos2].h;
                prefix2[i] = prefix2[i-1]+
                    Math.abs(posts[pos2].x-posts[posts[pos2].h].x);
            }
            posts[pos1].step1 = i;
            posts[pos2].step2 = i;
            v1 = !v1; v2 = !v2;
        }
        for (int i=0;i<N;i++) {
            
        }
    }
}