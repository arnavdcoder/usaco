import java.util.*;
import java.io.*;

public class Fence {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        ArrayList<Post> PsbyX = new ArrayList<Post>();
        ArrayList<Post> PsbyY = new ArrayList<Post>();
        ArrayList<Post> OPs = new ArrayList<Post>();
        boolean X = true;
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        for (int i=0;i<P;i++) {
            st = new StringTokenizer(br.readLine());
            Post p = new Post(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken()));
            PsbyX.add(p);
            PsbyY.add(p);
        }
        Collections.sort(PsbyX, new Compx());
        Collections.sort(PsbyY, new Compy());
        Post P1 = PsbyX.get(0);
        for (int i=0;i<P;i++) {
            OPs.add(P1);
            if (X) {
                
            } else {

            }
            X=!X;
        }
    }
}

final class Compx implements Comparator<Post> {
    public int compare(Post a, Post b) {
        if (a.x!=b.x) return Long.compare(a.x, b.x);
        else return Long.compare(a.y, b.y);
    }
}
final class Compy implements Comparator<Post> {
    public int compare(Post a, Post b) {
        if (a.y!=b.y) return Long.compare(a.y, b.y);
        else return Long.compare(a.x, b.x);
    }
}