import java.util.*;
import java.io.*;

public class Mex {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        ArrayList<Integer> Set = new ArrayList<Integer>();
        ArrayList<Integer> Alice = new ArrayList<Integer>();
        TreeSet<Integer> set = new TreeSet<Integer>();
        int N;
        for (int u=0;u<T;u++) {
            Set.clear();Alice.clear();set.clear();
            N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                int x = Integer.parseInt(st.nextToken());
                if (x>=0) {
                    if (Set.contains(x)) {Alice.add(x);Set.remove(Set.indexOf(x));set.remove(x);}
                    else if (Alice.contains(x)) {continue;}
                    else {Set.add(x);set.add(x);}
                }
            }
            Collections.sort(Set);
            boolean alice = true;
            int index = 0;
            while (index<Set.size()) {
                if (alice) {
                    Alice.add(Set.get(index));
                    if (Alice.get(Alice.size()-1)!=(Alice.size()-1)) {break;}
                    alice = false;
                } else {
                    if (set.higher(Alice.get(Alice.size()-1))==null) {index+=2;}
                    else {index=Set.indexOf(set.higher(Alice.get(Alice.size()-1)));
                    index++;}
                    alice = true;
                }
            }
            int ans = 0;
            while (Alice.contains(ans)) {ans++;}
            //if (ans==-1) {ans = Alice.size();}
            pw.println(ans);
            //pw.println(Set);
            //pw.println(set);
            //pw.println(Alice);
        }
        pw.close();
        br.close();
    }
}