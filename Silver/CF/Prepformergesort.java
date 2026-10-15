import java.util.*;
import java.io.*;

public class Prepformergesort {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] Arr = new int[N];
        ArrayList<TreeSet<Integer>> A = new ArrayList<TreeSet<Integer>>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        A.add(new TreeSet<Integer>());
        A.get(0).add(x);
        Arr[0] = x;
        for (int i=1;i<N;i++) {
            x = Integer.parseInt(st.nextToken());
            Arr[i] = x;
            bs(A, Arr[i]);
        }
        for (TreeSet<Integer> T : A) {
            String S = "";
            while (T.size()>0) {
                int curr = T.pollFirst();
                if (curr==0) continue;
                String toAdd = curr+" ";
                S+=toAdd;
            }
            if (S.length()>0) {
                pw.println(S);
            }
        }
        //pw.println(A.get(0));
        pw.close();
        br.close();
    }
    public static void bs(ArrayList<TreeSet<Integer>> A, int x) {
            if (A.get(A.size()-1).last()!=0) {
                A.add(new TreeSet<Integer>());
                A.get(A.size()-1).add(0);
            }
            int lo = 0;
            int hi = A.size()-1;
            //System.out.println(x + " " + lo + " " + hi);
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                //System.out.println(x + " " + lo + " " + hi + " " + mid);
                if (A.get(mid).last() < x) {
                    hi = mid;
                } else {
                    lo = mid+1;
                }
            }
            //System.out.println(x + " " + lo + " " + hi);
            A.get(lo).add(x);      
    }
}