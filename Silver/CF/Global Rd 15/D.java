import java.util.*;
import java.io.*;

public class D {
    static int [] Arr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Math.abs(Integer.parseInt(st.nextToken()));
            }
            int sumCnt = 0;
            int [][] use = generate(N);
            /*for (int [] a : use) {
                pw.println(Arrays.toString(a));
            }*/
            for (int i=0;i<use.length;i++) {
                int sum = 0;
                int index = 0;
                while (index<N) {
                    sum+=Arr[index]*use[i][index]-Arr[index];
                    index++;
                }
                if (sum==0) sumCnt++;
            }
            if (sumCnt>1) pw.println("yes");
            else pw.println("no");
        }
        pw.close();
        br.close();
    }
    public static int [][] generate(int N) {
        int [][] toReturn = new int[(int)Math.pow(3, N)][N];
        for (int num=0;num<Math.pow(3, N);num++) {
            int index = 0;
            int x = num;
            while (x>0) {
                toReturn[num][index] = x % 3;
                x/=3;index++;
            }
        }
        return toReturn;
    }
}