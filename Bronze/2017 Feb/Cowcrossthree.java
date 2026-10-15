import java.util.*;
import java.io.*;
import java.lang.*;

public class Cowcrossthree {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("cowqueue.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("cowqueue.out"));
        int N = Integer.parseInt(br.readLine());
        ArrayList<Cow> Cows = new ArrayList<Cow>();
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            Cows.add(new Cow(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }
        br.close();
        Collections.sort(Cows);
        int curtim = 0;
        for (int i=0;i<N;i++) {
            curtim = Math.max(curtim, Cows.get(i).arr);
            curtim+=Cows.get(i).tim;
        }
        pw.println(curtim);
        pw.close();

    }
}
final class Cow implements Comparable<Cow> {
    int arr;
    int tim;
    public Cow(int _arr, int _tim) {
        this.arr = _arr;
        this.tim = _tim;
    }
    public int compareTo(Cow C) {return Integer.compare(arr, C.arr);}
    //Switch arr, C.arr for reverse order (I think)
}