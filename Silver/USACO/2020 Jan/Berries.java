import java.util.*;
import java.io.*;

public class Berries {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("berries.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("berries.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken())/2;
        int [] Trees = new int [N];
        st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {Trees[i] = -(Integer.parseInt(st.nextToken()));}
        br.close();
        Arrays.sort(Trees);
        for (int i=0;i<N;i++) {Trees[i]*=-1;}
        int max = Trees[0];
        int [] Dup = Trees.clone();
        ArrayList<Integer> Baskets = new ArrayList<Integer>();
        int ans=0;
        for (int q=1;q<=max;q++) {
            Baskets.clear();
            Trees = Dup.clone();
            int filledBaskets = 0; int index = 0;
            while (filledBaskets<(2*K) && index<N) {
                if (Trees[index]>=q) {
                    Trees[index]-=q;
                    filledBaskets++;
                    Baskets.add(q);
                } else {Baskets.add(Trees[index]);index++;}
            }
            ans = Math.max(ans, calcAns(Baskets, K));
        }
        pw.println(ans);
        pw.close();
    }
    public static int calcAns(ArrayList<Integer> Arr, int K) {
        int toReturn = 0;
        Collections.sort(Arr);
        for (int i=Math.max(0, Arr.size()-(2*K));i<Arr.size()-K;i++) {toReturn+=Arr.get(i);}
        return toReturn;
    }
}