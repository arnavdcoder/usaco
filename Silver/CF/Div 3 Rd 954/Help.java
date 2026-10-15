import java.util.*;
import java.io.*;

public class Help {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int [] Arr = new int [15];
        int [] Prefix = new int [16];
        Prefix[0] = 0;
        for (int i=0;i<15;i++) {
            Arr[i] = Integer.parseInt(st.nextToken())*3+1;  
        }
        Arrays.sort(Arr);
        for (int i=1;i<16;i++) {
            if (i%2==1) Prefix[i] = Prefix[i-1] - Arr[i-1];
            else Prefix[i] = Prefix[i-1] + Arr[i-1];
        }
        pw.println(Arrays.toString(Arr));
        pw.println(Arrays.toString(Prefix));
        pw.close();
    }
}