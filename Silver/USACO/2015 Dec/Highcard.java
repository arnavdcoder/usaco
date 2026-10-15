import java.util.*;
import java.io.*;

public class Highcard {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("highcard.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("highcard.out"));
        int N = Integer.parseInt(br.readLine());
        TreeSet<Integer> Set = new TreeSet<Integer>();
        for (int i=0;i<2*N;i++) {
            Set.add(i+1);
        }
        ArrayList<Integer> Arr = new ArrayList<Integer>();
        for (int i=0;i<N;i++) {int x = Integer.parseInt(br.readLine());Set.remove(x);Arr.add(x);}
        br.close();
        int ans = 0;
        for (int ele : Arr) {
            if (ele > Set.last()) {Set.remove(Set.first());}
            else {Set.remove(Set.ceiling(ele));ans++;}
        }
        pw.println(ans);
        pw.close();
    }
}