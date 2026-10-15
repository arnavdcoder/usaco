import java.util.*;
import java.io.*;

public class Mooroute {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int [] Arr = new int[Integer.parseInt(br.readLine())+2];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=1;i<Arr.length-1;i++) {
            Arr[i] = Integer.parseInt(st.nextToken());
        }
        String ans = "";
        boolean right = true;
        int ind = 1;
        String toAdd = "R";
        int next = 1;
        while (Arr[1]!=0) {
            while (Arr[ind]<=Arr[ind + next])  {
                Arr[ind]--;
                ans+=toAdd;
                ind += next;
            } 
            Arr[ind]--;
            ans+=toAdd;
            right=!right;
            toAdd = right ? "R" : "L";
            next = right ? 1 : -1;
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}