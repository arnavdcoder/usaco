import java.util.*;
import java.lang.*;
import java.io.*;

public class Hoofball {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("hoofball.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("hoofball.out"));
        int N = Integer.parseInt(br.readLine());
        ArrayList<Cow> Cows = new ArrayList<Cow>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        for (int i=0;i<N;i++) {Cows.add(new Cow(Integer.parseInt(st.nextToken())));}
        Collections.sort(Cows);
        ArrayList<Integer> CircuitIndexes = new ArrayList<Integer>();
        boolean end = false;
        for (int i=0;i<N;i++) {
            while (Cows.get(i).visited==false) {
                Cows.get(i).visited = true;
                if (i==N-1) {end = true;break;}
                i = pass(Cows, i);
            }
            if (end) {break;}
            if (CircuitIndexes.contains(i)) {continue;}
            CircuitIndexes.add(i);
        }
        for (int element : CircuitIndexes) {pw.println(element);}
        pw.close();
        
    }
    public static int pass(ArrayList<Cow> Arr, int position) {
        if (position > 0 && position < Arr.size()-1) {
            int dist1 = Arr.get(position).pos - Arr.get(position-1).pos;
            int dist2 = Arr.get(position+1).pos - Arr.get(position).pos;
            if (dist1 <= dist2) {return position-1;}
            else {return position+1;}
        }
        else {
            if (position==0) {return 1;}
            else {return Arr.size()-2;}
        }
    }
}
final class Cow implements Comparable<Cow> {
    int pos;
    boolean visited;
    public Cow(int _pos) {
        this.pos = _pos;
        this.visited = false;
    }
    public int compareTo(Cow y) {return Integer.compare(pos, y.pos);}
}