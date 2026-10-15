import java.util.*;
import java.io.*;

public class Fireworks {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            long m = Long .parseLong(st.nextToken());
            pw.println(Math.floorDiv(m, b) + Math.floorDiv(m, a) + 2);
        }
        pw.close();
        br.close();
    }
}