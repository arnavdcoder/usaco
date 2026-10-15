import java.util.*;
import java.io.*;

public class Race {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("race.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("race.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long K = Long.parseLong(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int [] Xs = new int [N];
        //System.out.println("hi");
        for (int i=0;i<N;i++) {
            Xs[i] = Integer.parseInt(br.readLine());
        }
        //System.out.println();
        br.close();
        for (int i=0;i<N;i++) {
            int ans = 0;
            long currDist = K;
            int currSpeed = 0;
            int maxSpeed = Xs[i];
            while (currDist>0) {
                int futSpeed = currSpeed+1;
                long futDist = currDist - futSpeed;
                if (futDist<0) {futDist = 0;}
                if (Triang(futSpeed - maxSpeed)<=futDist) {
                    currSpeed = futSpeed;
                    currDist = futDist;
                    ans++;
                } else {
                    futDist++;futSpeed--;
                    if (Triang(futSpeed - maxSpeed)<=futDist) {
                        currSpeed = futSpeed;
                        currDist = futDist;
                        ans++;
                    } else {
                        currSpeed = futSpeed-1;
                        currDist = futDist+1;
                        ans++;
                    }
                }
                //System.out.println(currSpeed);
            }
            //pw.println();
            pw.println(ans);
        }
        pw.close();
    }
    public static long Triang(long Num) {
        //System.out.println(Num);
        if (Num<=0) {return 0;}
        else {return (Num+1)*Num/2;}
    }
}