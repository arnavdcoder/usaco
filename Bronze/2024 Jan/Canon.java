import java.util.*;
import java.io.*;

public class Canon {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st =new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int pos = Integer.parseInt(st.nextToken());
        int [][] Arr = new int[N][2];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0;j<2;j++) {
                Arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        br.close();
        int power = 1;
        boolean right = true;
        HashSet<Integer> BrokenTs = new HashSet<Integer>();
        for (long i=0;i<100000000;i++) {
            if (pos>N || pos<1) {break;}
            if (Arr[pos-1][0]==0) {
                power+=Arr[pos-1][1];
                right = !right;
            } else if (power>=Arr[pos-1][1]) {
                BrokenTs.add(pos);
            }
            if (right) {pos+=power;}
            else {pos-=power;}
        }
        pw.println(BrokenTs.size());
        pw.close();
    }
}
