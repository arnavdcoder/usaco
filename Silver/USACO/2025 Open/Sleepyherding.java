import java.util.*;
import java.io.*;

public class Sleepyherding {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        String problem = "herding";
        br = new BufferedReader(new FileReader(problem+".in"));
        pw = new PrintWriter(new FileWriter(problem+".out"));
        int N = Integer.parseInt(br.readLine());
        int [] arr = new int[N];
        for (int i=0;i<N;i++)
            arr[i] = Integer.parseInt(br.readLine());
        Arrays.sort(arr);
        //Min
        int max = 0;
        int right = 0;
        for (int left=0;left<N;left++) {
            while (right<N-1 && arr[right+1]-arr[left]<=N-1) {
                right++;
            }
            max = Math.max(max, right-left+1);
        }
        if (max==N-1) {
            if (arr[0]+1==arr[1] && arr[N-1]-arr[N-2]>2) {
                max--;
            } else if (arr[N-2]+1==arr[N-1] && arr[1]-arr[0]>2) {
                max--;
            }
        }
        pw.println(N-max);
        //Max
        pw.println(arr[N-1]-arr[0]-Math.min(arr[1]-arr[0], arr[N-1]-arr[N-2])-(N-2));
        pw.close();
        br.close();
    }
}