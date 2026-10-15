import java.io.*;
import java.util.*;

public class Fps {
    public static void main(String[] args) throws IOException {
        IO io = new IO();
        int N = io.newLine().nextInt();
        int P = io.nextInt();
        Post [] posts = new Post[P];
        for (int i=0;i<P;i++) {
            long [] input = io.readLongs(2);
            posts[i] = new Post(input[0], input[1], i);
        }
        Arrays.sort(posts, new X());
        for (int i=0;i<P-1;i+=2) {
            posts[i].ver = posts[i+1].id;
            posts[i+1].ver = posts[i].id;
        }
        Arrays.sort(posts, new Y());
        for (int i=0;i<P-1;i+=2) {
            posts[i].hor = posts[i+1].id;
            posts[i+1].hor = posts[i].id;
        }
        Arrays.sort(posts, new Id());
        Post [] ordered = new Post[P];
        ordered[0] = posts[0];
        ordered[P-1] = posts[ordered[0].ver];
        int ind = 1;
        long [] prefix = new long[P+1];
        boolean hor = true;
        while (ind<P-1) {
            if (hor) {
                ordered[ind] = posts[ordered[ind-1].hor];
                prefix[ind] = prefix[ind-1] + Math.abs(ordered[ind].x-ordered[ind-1].x);
            } else {
                ordered[ind] = posts[ordered[ind-1].ver];
                prefix[ind] = prefix[ind-1] + Math.abs(ordered[ind].y-ordered[ind-1].y);
            }
            ind++;
            hor = !hor;
        }
        prefix[prefix.length-2] = prefix[prefix.length-3] + Math.abs(ordered[P-1].x-ordered[P-2].x);
        prefix[prefix.length-1] = prefix[prefix.length-2] + Math.abs(ordered[P-1].y-ordered[0].y);
        ArrayList<Trip> x, y;
        x = new ArrayList<>();
        y = new ArrayList<>();
        for (int i=0;i<P;i++) {        
            long x1 = ordered[i].x;
            long x2 = ordered[(i+1)%P].x;
            long y1 = ordered[i].y;
            long y2 = ordered[(i+1)%P].y;
            Pair p = new Pair(i, (i+1)%P);
            if (x1==x2) {
                Trip t = new Trip(x1, Math.min(y1, y2), Math.max(y1, y2)-Math.min(y1, y2), true);
                t.p = p;
                x.add(t);
            } else {
                Trip t = new Trip(y1, Math.min(x1, x2), Math.max(x1, x2)-Math.min(x1, x2), false);
                t.p = p;
                y.add(t);
            }
        }
        Collections.sort(x);
        Collections.sort(y);
        int [] hits = new int[P+1];
        for (int i=0;i<N;i++) {
            long [] points = io.readLongs(4);
            Point start = new Point(points[0], points[1]);
            Point end = new Point(points[2], points[3]);
            Trip findxstart = findx(x, start);
            if (findxstart.cor!=-1) {
                if (findxstart.cor==start.x && start.y<=findxstart.start+findxstart.range && start.y>=findxstart.start) {

                } else {
                    findxstart.cor = -1;
                }
            }
            Trip findxend = findx(x, end);
            if (findxend.cor!=-1) {
                if (findxend.cor==end.x && end.y<=findxend.start+findxend.range && end.y>=findxend.start) {

                } else {
                    findxend.cor = -1;
                }
            }
            Trip findystart = findy(y, start);
            if (findxstart.cor!=-1) {
                if (findystart.cor==start.y && start.x<=findystart.start+findystart.range && start.x>=findystart.start) {

                } else {
                    findystart.cor = -1;
                }
            }
            Trip findyend = findy(y, end);
            if (findyend.cor!=-1) {
                if (findyend.cor==end.y && end.x<=findyend.start+findyend.range && end.x>=findyend.start) {

                } else {
                    findyend.cor = -1;
                }
            }
            ArrayList<Integer> startposts = new ArrayList<>();
            ArrayList<Integer> endposts = new ArrayList<>();
            if (findxstart.cor!=-1 && findystart.cor!=-1) {
                Pair p1 = findxstart.p;
                Pair p2 = findystart.p;
                if (p1.a==p2.a || p1.a==p2.b) startposts.add(p1.a);
                else startposts.add(p1.b);
            } else if (findxstart.cor!=-1) {
                Pair p = findxstart.p;
                startposts.add(p.b);
                startposts.add(p.a);
            } else {
                Pair p = findystart.p;
                startposts.add(p.b);
                startposts.add(p.a);
            }
            if (findxend.cor!=-1 && findyend.cor!=-1) {
                Pair p1 = findxend.p;
                Pair p2 = findyend.p;
                if (p1.a==p2.a || p1.a==p2.b) endposts.add(p1.a);
                else endposts.add(p1.b);
            } else if (findxend.cor!=-1) {
                Pair p = findxend.p;
                endposts.add(p.b);
                endposts.add(p.a);
            } else {
                Pair p = findyend.p;
                endposts.add(p.b);
                endposts.add(p.a);
            }
            if (endposts.size()==startposts.size() && endposts.get(0)==startposts.get(0)) {
                if (endposts.size()==1) {
                    int val = startposts.get(0);
                    hits[val]++;
                    hits[val+1]--;
                    continue;
                } else if (endposts.size()==2 && endposts.get(1)==startposts.get(1)) {
                    continue;
                }
            }
            long bestd = Long.MAX_VALUE;
            int bestsl = 0;
            int bestel = 0;
            for (int staloc : startposts) {
                for (int endloc : endposts) {
                    int first = Math.min(staloc, endloc);
                    int last = Math.max(endloc, staloc);
                    long curDist = Math.min(prefix[last]-prefix[first], prefix[prefix.length-1]-prefix[last]+prefix[first]);
                    curDist+=Math.abs(start.x-ordered[staloc].x) + Math.abs(start.y-ordered[staloc].y);
                    curDist+=Math.abs(end.x-ordered[endloc].x) + Math.abs(end.y-ordered[endloc].y);
                    if (curDist<bestd) {
                        bestd = curDist;
                        bestsl = staloc;
                        bestel = endloc;
                    }
                }
            }
            int first = Math.min(bestsl, bestel);
            int last = Math.max(bestsl, bestel);
            if (prefix[last]-prefix[first]<prefix[prefix.length-1]-prefix[last]+prefix[first]) {
                hits[first]++;
                hits[last+1]--;
            } else {
                hits[last]++;
                hits[0]++;
                hits[first+1]--;
            }
        }
        ordered[0].hits = hits[0];
        for (int i=1;i<P;i++) {
            hits[i]+=hits[i-1];
            ordered[i].hits = hits[i];
        }
        Arrays.sort(ordered, new Id());
        for (int i=0;i<P;i++) io.println(ordered[i].hits);
        //io.println(Arrays.toString(hits));
        io.printAll();
    }
    public static Trip findx(ArrayList<Trip> x, Point p) {
        int lo = 0;
        int hi = x.size()-1;
        Trip ans = new Trip(-1, lo, hi, true);
        while (lo<=hi) {
            int mid = (lo+hi)/2;
            if (x.get(mid).cor==p.x) {
                if (x.get(mid).start<=p.y) {
                    ans = x.get(mid);
                    lo = mid+1;
                } else {
                    hi = mid-1;
                }
            } else if (x.get(mid).cor<p.x) {
                lo = mid+1;
            } else {
                hi = mid-1;
            }
        }
        return ans.clone();
    }
    public static Trip findy(ArrayList<Trip> x, Point p) {
        int lo = 0;
        int hi = x.size()-1;
        Trip ans = new Trip(-1, lo, hi, false);
        while (lo<=hi) {
            int mid = (lo+hi)/2;
            if (x.get(mid).cor==p.y) {
                if (x.get(mid).start<=p.x) {
                    ans = x.get(mid);
                    lo = mid+1;
                } else {
                    hi = mid-1;
                }
            } else if (x.get(mid).cor<p.y) {
                lo = mid+1;
            } else {
                hi = mid-1;
            }
        }
        return ans.clone();
    }
}
class Trip implements Comparable<Trip> {
    long cor;
    long start;
    long range;
    boolean x;
    Pair p;
    public Trip(long cor, long s, long r, boolean x) {
        start = s;
        range = r;
        this.cor = cor;
        this.x = x;
    }
    public int compareTo(Trip t) {
        if (cor!=t.cor) return Long.compare(cor, t.cor);
        else return Long.compare(start, t.start);
    }
    public boolean equals(Trip t) {
        return cor == t.cor && start==t.start && range==t.range && x==t.x;
    }
    public String toString() {
        return "Coordinate: "+cor+"\nStart: "+start+"\nRange: "+range+"\nAxis: "+(x?"X":"Y");
    }
    public Trip clone() {
        Trip toR = new Trip(cor, start, range, x);
        toR.p = p;
        return toR;
    }
}
class Id implements Comparator<Post> {
    public int compare(Post a, Post b) {
        return Integer.compare(a.id, b.id);
    }
}
class X implements Comparator<Point> {
    public int compare(Point a, Point b) {
        if (a.x!=b.x) return Long.compare(a.x, b.x);
        else return Long.compare(a.y, b.y);
    }
}
class Y implements Comparator<Point> {
    public int compare(Point a, Point b) {
        if (a.y!=b.y) return Long.compare(a.y, b.y);
        else return Long.compare(a.x, b.x);
    }
}
class Point {
    long x, y;
    public Point() {
        x = 0;
        y = 0;
    }
    public Point(long[] a) {
        x = a[0];
        y = a[1];
    }
    public Point(long a, long b) {
        x = a;
        y = b;
    }
    public String toString() {
        return x+" "+y;
    }
}
class Post extends Point {
    int id;
    int hor;
    int ver;
    int hits;
    public Post(long[]a, int id) {
        super();
        x = a[0];
        y = a[1];
        this.id = id;
    }
    public Post(long a, long b, int id) {
        super();
        x = a;
        y = b;
        this.id = id;
    }
}
class Pair {
    int a, b;
    public Pair(int x, int y) {
        a  = x;
        b = y;
    }
    public String toString() {
        return a+" "+b;
    }
}
class IO {
    BufferedReader br;
    PrintWriter pw;
    StringTokenizer st;
    public IO() {
        br = new BufferedReader(new InputStreamReader(System.in));
        pw = new PrintWriter(System.out);
    }
    public IO(String file) throws IOException {
        br = new BufferedReader(new FileReader(file+".in"));
        pw = new PrintWriter(new FileWriter(file+".out"));
    }
    public IO newLine() throws IOException {
        st = new StringTokenizer(br.readLine());
        return this;
    }
    public int intl() throws IOException {
        return Integer.parseInt(br.readLine());
    }
    public long longl() throws IOException {
        return Long.parseLong(br.readLine());
    }
    public int nextInt() {
        return Integer.parseInt(st.nextToken());
    }
    public String next() {
        return st.nextToken();
    }
    public long nextLong() {
        return Long.parseLong(st.nextToken());
    }
    public IO println(Object s) {
        pw.println(s);
        return this;
    }
    public IO print(Object s) {
        pw.print(s);
        return this;
    }
    public IO closein() throws IOException {
        br.close();
        return this;
    }
    public IO printAll() {
        pw.close();
        return this;
    }
    public int [] readInts(int num) throws IOException {
        int [] read = new int[num];
        newLine();
        for (int i=0;i<num;i++) read[i] = nextInt();
        return read;
    }
    public long[] readLongs(int num) throws IOException {
        long [] read = new long[num];
        newLine();
        for (int i=0;i<num;i++) read[i] = nextLong();
        return read;
    }
    public int [] readIntsl(int num) throws IOException {
        int [] read = new int[num];
        for (int i=0;i<num;i++) read[i] = intl();
        return read;
    }
    public long [] readLongsl(int num) throws IOException {
        long [] read = new long[num];
        for (int i=0;i<num;i++) read[i] = longl();
        return read;
    }
}