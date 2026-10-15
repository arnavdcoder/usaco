import java.util.*;
import java.io.*;

public class Arrayfix {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] Arr;
        String ans;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            ans = "YES";
            for (int i=0;i<N-1;i++) {
                Arr[i] = split(i, Arr);
                if (Arr[i]>Arr[i+1]) {
                    ans = "NO";
                }
            }
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
    public static int split(int index, int [] Arr) {
        if (Arr[index]<10) return Arr[index];
        if (index==0) {
            int a = Arr[index]/10;
            int b = Arr[index]%10;
            if (a>b) return Arr[index];
            else return b;
        } else {
            int a = Arr[index]/10;
            int b = Arr[index]%10;
            if (a > b || a<Arr[index-1]) return Arr[index];
            else return b;
        }
        
    }
}