import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        TreeMap<Integer, Integer> pa = new TreeMap<Integer, Integer>();
        TreeMap<Integer, Integer> ga = new TreeMap<Integer, Integer>();
        StringTokenizer st1, st2;
        st1 = new StringTokenizer(br.readLine());
        st2 = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            pa.put(Integer.parseInt(st1.nextToken()), i);
            ga.put(Integer.parseInt(st2.nextToken()), i);
        }
        long ans = 0;
        //MEX = 1
        int p1 = pa.get(1);
        int g1 = ga.get(1);
        int min = Math.min(p1, g1);
        int max = Math.max(p1, g1);
        ans+=(long)(min)*(min-1)/2;
        ans+=(long)min;
        ans+=(long)(N-max-1)*(N-max-2)/2;
        ans+=(long)N-max-1;
        ans+=Math.max(0, (long)(max-min-1)*(max-min-2)/2);
        ans+=(long)max-min-1;
        //max-min-1C2 + max-min-1
        //pw.println(ans);
        for (int i=2;i<N+1;i++) {
            min = Math.min(min, Math.min(pa.get(i-1), ga.get(i-1)));
            max = Math.max(max, Math.max(pa.get(i-1), ga.get(i-1)));
            //pw.println("MEX: " + i + " | Min: " + min + " | Max: " + max);
            int left = Math.min(pa.get(i), ga.get(i));
            int right = Math.max(pa.get(i), ga.get(i));
            if (right>min && right<max || left>min && left<max) continue;
            if (left>max) {
                right = left;
                left = -1;
            }
            else if (right<min) {
                left = right;
                right = N;
            }
            //pw.println("MEX: "+ i + " | toAdd: " + (right-max)*(min-left));
            ans+=(long)(right-max)*(min-left);
        }
        ans+=1;
        pw.println(ans);
        pw.close();
        br.close();
    }
}