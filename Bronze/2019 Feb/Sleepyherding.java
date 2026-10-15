import java.util.*;
import java.io.*;

public class Sleepyherding {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("herding.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("herding.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int [] Nums = new int[3];
        for (int i=0;i<3;i++) {
            Nums[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(Nums);
        int ansmax, ansmin;
        int d1 = Nums[1] - Nums[0];
        int d2 = Nums[2] - Nums[1];
        int max = Math.max(d1, d2);
        int min = Math.min(d1, d2);
        if (max==1) {ansmax = 0;}
        else if (max==2) {ansmax = 1;}
        else {ansmax = max-1;}
        if (min==1) {if (max==1) {ansmin=0;} else if (max==2) {ansmin=1;} else {ansmin=2;}}
        else if (min==2) {ansmin = 1;}
        else {ansmin = 2;}
        pw.println(ansmin);
        pw.println(ansmax);
        pw.close();
    }
}