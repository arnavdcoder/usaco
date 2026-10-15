import java.util.*;
import java.io.*;

public class Problemone {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st =new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int pos = Integer.parseInt(st.nextToken());
        pos--;
        int [][] Arr = new int[N][3];
        int numTargets = 0;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0;j<2;j++) {
                Arr[i][j] = Integer.parseInt(st.nextToken());
            }
            if (Arr[i][0]==1) {numTargets++;}
            Arr[i][2] = 0;
        }
        br.close();
        int power = 1;
        int dir = 1;
        int ans = 0;
        while (pos<N && pos>=0) {
            if (Arr[pos][0]==0) {
                power+=Arr[pos][1];
                dir*=-1;
            } else if (power>=Arr[pos][1] && Arr[pos][2]==0) {
                Arr[pos][2]=1;
                ans++;
                if (ans==numTargets) {break;}
            }
            pos+=power*dir;
        }
        pw.println(ans);
        pw.close();
    }
}