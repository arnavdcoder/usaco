import java.util.*;
import java.io.*;

public class Yearofcow {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int [] a = new int[N+1];
        for (int i=0;i<N;i++) a[i] = Integer.parseInt(br.readLine());
        br.close();
        a[N] = 0;
        Arrays.sort(a);
        int year = a[N]+11; year/=12; year*=12;
        int ans = year;
        ArrayList<Integer> saves = new ArrayList<>();
        for (int i=N;i>=0;i--) {
            int distNormal = year-a[i];
            int distTele = year%12 + (12-(a[i]%12))%12;
            if (distTele<distNormal) saves.add(distNormal-distTele);
            year = a[i];
        }
        Collections.sort(saves);
        for (int i=saves.size()-1;i>=Math.max(0, saves.size()-K+1);i--) {
            ans-=saves.get(i);
        }
        //pw.println(saves);
        pw.println(ans);
        pw.close();

    }
}