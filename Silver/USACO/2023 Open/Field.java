import java.util.*;
import java.io.*;

public class Field {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int C = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        ArrayList<Integer> Done = new ArrayList<Integer>();
        ArrayList<Integer> Answers = new ArrayList<Integer>();
        String [] S = new String[N];
        int [] Arr = new int [N];
        for (int i=0;i<N;i++) {
            S[i] = br.readLine();
            //System.out.println("null");
        }
        //System.out.println("null");
        for (int i=0;i<N;i++) {
            int x = 0;
            for (int j=0;j<C;j++) {
                char c = S[i].charAt(j);
                if (c=='G') {x+=(((long)(1))<<j);}
            }
            Arr[i] = x;
        }
        //System.out.println("hi");
        //int [] Arr = {12, 27, 30, 41, 56, 68};
        //Arrays.sort(Arr);
        int [] ans = new int[N];
        for (int i=0;i<Arr.length-1;i++) {
            if (Done.contains(Arr[i])) {pw.println(Answers.get(Done.indexOf(Arr[i])));continue;}
            ans[i] = 0;
            for (int j=i+1;j<Arr.length;j++) {
                //if(i==j) {continue;}
                int somevariable = xorToDif(Arr[i]^Arr[j]);
                ans[i] = Math.max(ans[i], somevariable);
                ans[j] = Math.max(ans[j], somevariable);
            }
            pw.println(ans[i]);
            Done.add(Arr[i]);
            Answers.add(ans[i]);
        }
        pw.println(ans[N-1]);
        pw.close();
        br.close();
    }
    public static int xorToDif(int x) {
        int cnt = 0;
        int b = x;
        while (b>0) {
            if ((b&1)==1) cnt++;
            b>>=1;
            //System.out.println(b);
        }
        return cnt;
    }
}