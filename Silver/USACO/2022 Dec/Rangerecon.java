import java.util.*;
import java.io.*;

public class Rangerecon {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [][] input = new int[N][N];
        StringTokenizer st;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=i;j<N;j++) {
                input[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int [] Arr = new int[N];
        Arr[N-1] = 0;
        for (int i=N-2;i>=0;i--) {
            Arr[i] = Arr[i+1]+input[i][i+1];
            int max = Arr[i];
            int min = Arr[i];
            boolean works = true;
            for (int j=i+1;j<N;j++) {
                max = Math.max(max, Arr[j]);
                min = Math.min(min, Arr[j]);
                if (max-min!=input[i][j]) {works = false;break;}
            }
            if (!works) Arr[i]-=2*input[i][i+1];
        }
        String S = "";
        for (int i=0;i<N-1;i++) {
            S+=Arr[i]+" ";
        }
        S+=Arr[N-1];
        pw.println(S);
        pw.close();
        br.close();
    }
}
class Pair {
    int a, b, r;
    public Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }
}